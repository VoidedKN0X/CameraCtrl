package com.vknxworks.cameractrl.camera

import java.io.File
import java.io.IOException
import java.io.RandomAccessFile

/**
 * Whether a photo or video was finished, told by the file itself and not by whether Android can open it right now.
 * An [IOException] means the file couldn't be read, which says nothing about it.
 */
object Contents {
    /** False for what was cut off, and for anything that isn't a JPEG, DNG or MP4. */
    @Throws(IOException::class)
    fun finished(file: File): Boolean = RandomAccessFile(file, "r").use { f ->
        if (f.length() < 16) return false
        val head = ByteArray(8).also { f.readFully(it) }
        when {
            head[0] == 0xFF.toByte() && head[1] == 0xD8.toByte() -> jpeg(f)
            head[0] == 'I'.code.toByte() && head[1] == 'I'.code.toByte() && head[2].toInt() == 42 -> tiff(f, true)
            head[0] == 'M'.code.toByte() && head[1] == 'M'.code.toByte() && head[3].toInt() == 42 -> tiff(f, false)
            String(head, 4, 4, Charsets.ISO_8859_1) == "ftyp" -> mp4(f)
            else -> false
        }
    }

    /** From its start to its end mark, which comes after the picture data and not only in the small preview at the start. */
    private fun jpeg(f: RandomAccessFile): Boolean {
        var at = 2L
        while (at + 4 <= f.length()) {
            f.seek(at)
            if (f.read() != 0xFF) return false
            val marker = f.read()
            if (marker == 0xFF) { at++; continue }
            val next = at + 2 + f.readUnsignedShort()
            if (marker != 0xDA) { at = next; continue }
            // The picture itself: 0xFF in it is always followed by 0 or a restart mark.
            f.seek(minOf(next, f.length()))
            val buf = ByteArray(64 * 1024)
            var last = 0
            while (true) {
                val n = f.read(buf)
                if (n < 0) return false
                for (i in 0 until n) {
                    val b = buf[i].toInt() and 0xFF
                    if (last == 0xFF && b == 0xD9) return true
                    last = b
                }
            }
        }
        return false
    }

    /** A DNG says where each part of the picture is; the file has to reach that far. */
    private fun tiff(f: RandomAccessFile, little: Boolean): Boolean {
        fun u16(): Int = f.readUnsignedShort().let { if (little) Integer.reverseBytes(it) ushr 16 else it }
        fun u32(): Long = f.readInt().let { if (little) Integer.reverseBytes(it) else it }.toLong() and 0xFFFFFFFFL
        val length = f.length()
        val todo = ArrayDeque<Long>()
        f.seek(4)
        todo += u32()
        val seen = HashSet<Long>()
        var picture = false
        while (todo.isNotEmpty()) {
            val at = todo.removeFirst()
            if (!seen.add(at) || seen.size > 64) continue
            if (at < 8 || at + 2 > length) return false
            f.seek(at)
            val n = u16()
            if (at + 2 + n * 12L + 4 > length) return false
            var offsets = emptyList<Long>()
            var sizes = emptyList<Long>()
            for (i in 0 until n) {
                f.seek(at + 2 + i * 12L)
                val tag = u16()
                val type = u16()
                val count = u32()
                val size = count * when (type) { 3, 8 -> 2; 4, 9, 11, 13 -> 4; 5, 10, 12 -> 8; else -> 1 }
                val from = if (size <= 4) f.filePointer else u32()
                if (from + size > length) return false
                // Where the parts of the picture are and how big (strips or tiles), and further directories.
                if (tag != 273 && tag != 279 && tag != 324 && tag != 325 && tag != 330 || type != 3 && type != 4 && type != 13) continue
                f.seek(from)
                val values = List(count.toInt()) { if (type == 3) u16().toLong() else u32() }
                when (tag) {
                    273, 324 -> offsets = values
                    279, 325 -> sizes = values
                    else -> todo += values
                }
            }
            if (offsets.size != sizes.size) return false
            if (offsets.zip(sizes).any { (o, s) -> o + s > length }) return false
            if (sizes.any { it > 0 }) picture = true
            f.seek(at + 2 + n * 12L)
            val next = u32()
            if (next != 0L) todo += next
        }
        return picture
    }

    /** Its boxes fill the file exactly, with sound or picture data and the index that is only written at the very end. */
    private fun mp4(f: RandomAccessFile): Boolean {
        var at = 0L
        var index = false
        var data = false
        while (at < f.length()) {
            if (at + 8 > f.length()) return false
            f.seek(at)
            var size = f.readInt().toLong() and 0xFFFFFFFFL
            val name = String(ByteArray(4).also { f.readFully(it) }, Charsets.ISO_8859_1)
            var head = 8
            if (size == 1L) {
                if (at + 16 > f.length()) return false
                size = f.readLong()
                head = 16
            }
            if (size < head || size > f.length() - at) return false
            if (name == "moov") index = size > head
            if (name == "mdat" && size > head) data = true
            at += size
        }
        return index && data
    }
}
