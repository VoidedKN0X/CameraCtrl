package com.vknxworks.cameractrl.camera

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.ByteArrayOutputStream
import java.io.DataOutputStream
import java.io.File
import java.io.FileNotFoundException
import java.nio.ByteBuffer
import java.nio.ByteOrder

class ContentsTest {
    private fun finished(b: ByteArray): Boolean {
        val f = File.createTempFile("contents", ".part")
        try { f.writeBytes(b); return Contents.finished(f) } finally { f.delete() }
    }

    /** Whole at its full length, and at no other. */
    private fun onlyWhole(b: ByteArray, from: Int = 0, until: Int = b.size) {
        assertTrue(finished(b))
        for (n in from until until) assertFalse("cut off after $n of ${b.size}", finished(b.copyOf(n)))
    }

    private fun box(name: String, size: Int) = ByteArrayOutputStream().also { o ->
        DataOutputStream(o).apply { writeInt(8 + size); writeBytes(name); write(ByteArray(size)) }
    }.toByteArray()

    @Test fun mp4() {
        onlyWhole(box("ftyp", 16) + box("free", 40) + box("mdat", 300) + box("moov", 90))
        onlyWhole(box("ftyp", 16) + box("moov", 90) + box("mdat", 300))
        assertFalse(finished(box("ftyp", 16) + box("mdat", 300)))
        assertFalse(finished(box("ftyp", 16) + box("mdat", 0) + box("moov", 90)))
        // What Android's writer has in place of a size until it is done.
        assertFalse(finished(box("ftyp", 16) + "????mdat".toByteArray() + ByteArray(500)))
    }

    @Test fun jpeg() {
        fun part(marker: Int, d: ByteArray) = byteArrayOf(0xFF.toByte(), marker.toByte(), 0, (d.size + 2).toByte()) + d
        val end = byteArrayOf(0xFF.toByte(), 0xD9.toByte())
        // A preview with an end mark of its own, and picture data with 0xFF in it.
        val b = byteArrayOf(0xFF.toByte(), 0xD8.toByte()) + part(0xE1, ByteArray(40) + end + ByteArray(6)) + part(0xDA, ByteArray(10)) +
            ByteArray(200) { 7 } + byteArrayOf(0xFF.toByte(), 0) + ByteArray(50) { 9 } + end
        onlyWhole(b)
        assertTrue(finished(b + ByteArray(30)))
    }

    @Test fun dng() {
        for (order in listOf(ByteOrder.LITTLE_ENDIAN, ByteOrder.BIG_ENDIAN)) {
            val b = ByteBuffer.allocate(400).order(order)
            b.put(if (order == ByteOrder.LITTLE_ENDIAN) "II".toByteArray() else "MM".toByteArray()).putShort(42).putInt(8)
            fun entry(tag: Int, type: Int, count: Int, value: Int) { b.putShort(tag.toShort()).putShort(type.toShort()).putInt(count).putInt(value) }
            b.putShort(3)
            entry(273, 4, 2, 60); entry(279, 4, 2, 68); entry(330, 4, 1, 80)
            b.putInt(0)
            b.position(60); b.putInt(200).putInt(300).putInt(100).putInt(50)
            b.position(80); b.putShort(2); entry(324, 4, 1, 350); entry(325, 4, 1, 50); b.putInt(0)
            onlyWhole(b.array())
        }
    }

    @Test fun anythingElseIsNot() {
        assertFalse(finished(ByteArray(500)))
        assertFalse(finished(ByteArray(0)))
    }

    @Test(expected = FileNotFoundException::class) fun unreadableIsNotCutOff() { Contents.finished(File("/does/not/exist")) }
}
