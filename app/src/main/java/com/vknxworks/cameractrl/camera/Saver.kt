package com.vknxworks.cameractrl.camera

import android.content.ContentUris
import android.content.ContentValues
import android.content.Context
import android.graphics.ImageFormat
import android.hardware.camera2.DngCreator
import android.hardware.camera2.TotalCaptureResult
import android.media.ExifInterface
import android.media.Image
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.util.Size
import com.vknxworks.cameractrl.container
import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.math.min

/**
 * Saves into DCIM/CameraCtrl (photos) and Movies/CameraCtrl (videos) through MediaStore. No location is
 * ever written: CameraCtrl doesn't have the location permission.
 */
object Saver {
    fun insert(context: Context, name: String, mime: String, video: Boolean): Uri? {
        val values = ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME, name)
            put(MediaStore.MediaColumns.MIME_TYPE, mime)
            put(MediaStore.MediaColumns.RELATIVE_PATH, (if (video) Environment.DIRECTORY_MOVIES else Environment.DIRECTORY_DCIM) + "/CameraCtrl")
            put(MediaStore.MediaColumns.DATE_TAKEN, System.currentTimeMillis())
            put(MediaStore.MediaColumns.IS_PENDING, 1)
        }
        return runCatching { context.contentResolver.insert(collection(video), values) }.getOrNull()
    }

    private fun collection(video: Boolean): Uri =
        if (video) MediaStore.Video.Media.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY)
        else MediaStore.Images.Media.getContentUri(MediaStore.VOLUME_EXTERNAL_PRIMARY)

    /** Makes a finished entry visible to other apps. False when the library refused. */
    fun publish(context: Context, uri: Uri): Boolean =
        runCatching { context.contentResolver.update(uri, ContentValues().apply { put(MediaStore.MediaColumns.IS_PENDING, 0) }, null, null) > 0 }.getOrDefault(false)

    fun delete(context: Context, uri: Uri) {
        runCatching { context.contentResolver.delete(uri, null, null) }
    }

    /** The bytes stored so far under [uri], or -1 when that can't be told. */
    fun size(context: Context, uri: Uri): Long =
        runCatching { context.contentResolver.openFileDescriptor(uri, "r")!!.use { it.statSize } }.getOrDefault(-1L)

    /** The phone's library for [KeptShots]: the folder and kind follow from the name. */
    fun library(context: Context) = object : Library {
        private fun video(name: String) = name.endsWith(".mp4")

        override fun add(name: String, write: (java.io.OutputStream) -> Unit): String? {
            val mime = when {
                video(name) -> "video/mp4"
                name.endsWith(".dng") -> "image/x-adobe-dng"
                else -> "image/jpeg"
            }
            val uri = insert(context, name, mime, video(name)) ?: return null
            val ok = runCatching { context.contentResolver.openOutputStream(uri)!!.use(write) }.isSuccess && publish(context, uri)
            if (!ok) {
                delete(context, uri)
                return null
            }
            return uri.toString()
        }

        override fun find(name: String, file: java.io.File): String? = runCatching {
            // Only visible entries of this app's own: without a permission no others are returned.
            context.contentResolver.query(
                collection(video(name)), arrayOf(MediaStore.MediaColumns._ID),
                "${MediaStore.MediaColumns.DISPLAY_NAME} = ? AND ${MediaStore.MediaColumns.SIZE} = ?", arrayOf(name, file.length().toString()), null,
            )?.use { c -> if (c.moveToFirst()) ContentUris.withAppendedId(collection(video(name)), c.getLong(0)) else null }
                ?.takeIf { uri -> same(context.contentResolver.openInputStream(uri)!!, file.inputStream()) }?.toString()
        }.getOrNull()

        override fun publish(id: String): Boolean {
            val uri = Uri.parse(id)
            if (publish(context, uri)) return true
            // Gone (you deleted it, or Android did) is known only when the library answers.
            return runCatching {
                context.contentResolver.query(uri, arrayOf(MediaStore.MediaColumns._ID), Bundle().apply { putInt(MediaStore.QUERY_ARG_MATCH_PENDING, MediaStore.MATCH_INCLUDE) }, null)!!
                    .use { it.count == 0 }
            }.getOrDefault(false)
        }
    }

    private fun same(a: java.io.InputStream, b: java.io.InputStream): Boolean = a.buffered().use { x ->
        b.buffered().use { y ->
            while (true) {
                val c = x.read()
                if (c != y.read()) return false
                if (c < 0) return true
            }
            @Suppress("UNREACHABLE_CODE") false
        }
    }

    /** Whether [file] is a complete photo or a video that plays. */
    fun whole(file: java.io.File): Boolean =
        if (".mp4" in file.name) plays { it.setDataSource(file.absolutePath) }
        else runCatching {
            java.io.RandomAccessFile(file, "r").use { f ->
                f.length() > 4 && f.readUnsignedShort() == 0xFFD8 && f.run { seek(length() - 2); readUnsignedShort() } == 0xFFD9
            }
        }.getOrDefault(false)

    fun plays(context: Context, uri: Uri): Boolean = plays { it.setDataSource(context, uri) }

    private fun plays(open: (MediaMetadataRetriever) -> Unit): Boolean = runCatching {
        MediaMetadataRetriever().use { r ->
            open(r)
            r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_HAS_VIDEO) != null &&
                (r.extractMetadata(MediaMetadataRetriever.METADATA_KEY_DURATION)?.toLongOrNull() ?: 0L) > 0L
        }
    }.getOrDefault(false)

    fun jpegBytes(image: Image): ByteArray {
        val buf = image.planes[0].buffer
        return ByteArray(buf.remaining()).also { buf.get(it) }
    }

    fun saveJpegBytes(context: Context, bytes: ByteArray, name: String): Uri? =
        context.container.kept.add("$name.jpg") { it.write(bytes) }?.let(Uri::parse)

    /** RAW16 is written as it comes; RAW10 and RAW12 are unpacked to 16 bits per pixel first. All become DNG files. */
    fun saveRaw(context: Context, image: Image, lens: Lens, result: TotalCaptureResult, orientation: Int, name: String): Uri? {
        val res = lens.physicalId?.let { result.physicalCameraTotalResults[it] } ?: result
        return context.container.kept.add("$name.dng") { out ->
            DngCreator(lens.chars, res).use { dng ->
                dng.setOrientation(exifOrientation(orientation))
                when (image.format) {
                    ImageFormat.RAW_SENSOR -> dng.writeImage(out, image)
                    ImageFormat.RAW10, ImageFormat.RAW12 -> dng.writeByteBuffer(out, Size(image.width, image.height), unpack(image), 0)
                    else -> throw IllegalArgumentException("unsupported raw format")
                }
            }
        }?.let(Uri::parse)
    }

    private fun exifOrientation(degrees: Int) = when (degrees) {
        90 -> ExifInterface.ORIENTATION_ROTATE_90
        180 -> ExifInterface.ORIENTATION_ROTATE_180
        270 -> ExifInterface.ORIENTATION_ROTATE_270
        else -> ExifInterface.ORIENTATION_NORMAL
    }

    /**
     * Android's packed RAW layouts to plain 16-bit samples.
     * RAW10: 4 pixels in 5 bytes (the high 8 bits of each, then a byte with their low 2 bits).
     * RAW12: 2 pixels in 3 bytes (the high 8 bits of each, then a byte with their low 4 bits).
     */
    private fun unpack(image: Image): ByteBuffer {
        val w = image.width
        val h = image.height
        val plane = image.planes[0]
        val src = plane.buffer
        val stride = plane.rowStride
        val out = ByteBuffer.allocateDirect(w * h * 2).order(ByteOrder.nativeOrder())
        val row = ByteArray(stride)
        val raw10 = image.format == ImageFormat.RAW10
        for (y in 0 until h) {
            src.position(y * stride)
            val n = min(stride, src.remaining())
            src.get(row, 0, n)
            var x = 0
            var i = 0
            if (raw10) {
                while (x + 3 < w && i + 4 < n) {
                    val lo = row[i + 4].toInt() and 0xff
                    for (k in 0 until 4) {
                        val hi = row[i + k].toInt() and 0xff
                        out.putShort(((hi shl 2) or ((lo shr (2 * k)) and 0x3)).toShort())
                    }
                    x += 4
                    i += 5
                }
            } else {
                while (x + 1 < w && i + 2 < n) {
                    val lo = row[i + 2].toInt() and 0xff
                    out.putShort((((row[i].toInt() and 0xff) shl 4) or (lo and 0xf)).toShort())
                    out.putShort((((row[i + 1].toInt() and 0xff) shl 4) or ((lo shr 4) and 0xf)).toShort())
                    x += 2
                    i += 3
                }
            }
            // Pad a short last row so the buffer always holds width × height samples.
            while (x < w) { out.putShort(0); x++ }
        }
        out.rewind()
        return out
    }
}
