package com.vknxworks.cameractrl.camera

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.io.File
import java.io.IOException
import java.io.OutputStream
import java.nio.file.Files

/** Something finished that the library refuses is never lost, and comes into the library once, later. */
class KeptShotsTest {
    private class FakeLibrary : Library {
        val stored = LinkedHashMap<String, String>()
        val hidden = mutableSetOf<String>()
        var refuses = false
        /** The app is closed right after this one was stored. */
        var killAfter = false

        override fun add(name: String, write: (OutputStream) -> Unit): String? {
            if (refuses) return null
            val out = java.io.ByteArrayOutputStream()
            try { write(out) } catch (e: IOException) { return null }
            check(name !in stored) { "twice in the library" }
            stored[name] = out.toString()
            if (killAfter) throw Error("killed")
            return name
        }

        override fun find(name: String, file: File) = name.takeIf { stored[it] == file.readText() }
        override fun publish(id: String): Boolean = !refuses.also { if (!it) hidden -= id }
    }

    private lateinit var dir: File
    private val library = FakeLibrary()

    @Before fun setUp() { dir = Files.createTempDirectory("kept").toFile() }
    @After fun tearDown() { dir.deleteRecursively() }

    private fun shots() = KeptShots(File(dir, "unsaved"), library) { it.readText().endsWith("end") }
    private fun left() = File(dir, "unsaved").listFiles().orEmpty().map { it.name }
    private fun KeptShots.make(name: String, text: String = "$name end") = part(name).also { it.writeText(text) }

    @Test fun whatIsSavedLeavesNothingBehind() {
        val s = shots()
        assertNotNull(s.finished(s.make("a.mp4"), "a.mp4"))
        assertEquals(mapOf("a.mp4" to "a.mp4 end"), library.stored)
        assertEquals(emptyList<String>(), left())
        assertEquals(0, s.waiting.value)
    }

    @Test fun whatTheLibraryRefusesStaysAndIsSavedAfterARestart() {
        library.refuses = true
        val s = shots()
        assertNull(s.finished(s.make("a.mp4"), "a.mp4"))
        assertNull(s.add("b.jpg") { it.write("b end".toByteArray()) })
        assertTrue(s.isKept("a.mp4") && s.isKept("b.jpg"))
        assertEquals(2, s.waiting.value)
        s.retry()
        assertEquals(2, s.waiting.value)

        val again = shots()
        again.recover(Long.MAX_VALUE)
        assertEquals(2, again.waiting.value)
        library.refuses = false
        again.retry()
        assertEquals(0, again.waiting.value)
        assertEquals(mapOf("a.mp4" to "a.mp4 end", "b.jpg" to "b end"), library.stored)
        assertEquals(emptyList<String>(), left())
    }

    @Test fun closedBetweenSavingAndRemovingItIsNotSavedTwice() {
        library.killAfter = true
        val s = shots()
        runCatching { s.finished(s.make("a.mp4"), "a.mp4") }.onSuccess { error("should have been killed") }
        library.killAfter = false
        assertEquals(listOf("a.mp4"), left())
        shots().recover(Long.MAX_VALUE)
        assertEquals(1, library.stored.size)
        assertEquals(emptyList<String>(), left())
    }

    @Test fun afterACutOffOnlyWhatIsWholeIsKept() {
        val s = shots()
        s.make("whole.mp4")
        s.make("half.mp4", "ha")
        val old = File(dir, "night-CTRL_1_NIGHT.jpg").also { it.writeText("old end") }
        val oldHalf = File(dir, "CTRL_2_TIMELAPSE.mp4").also { it.writeText("o") }
        shots().recover(Long.MAX_VALUE, listOf(old, oldHalf))
        assertEquals(mapOf("CTRL_1_NIGHT.jpg" to "old end", "whole.mp4" to "whole.mp4 end"), library.stored.toSortedMap().toMap())
        // Refused once: one failed read isn't proof.
        assertEquals(setOf("half.mp4.refused", "CTRL_2_TIMELAPSE.mp4.refused"), left().toSet())
        assertEquals(0, s.waiting.value)
        shots().recover(Long.MAX_VALUE)
        assertEquals(emptyList<String>(), left())
        assertFalse(old.exists() || oldHalf.exists())
    }

    @Test fun oneFailedReadLosesNothing() {
        shots().make("a.mp4")
        KeptShots(File(dir, "unsaved"), library) { false }.recover(Long.MAX_VALUE)
        assertEquals(listOf("a.mp4.refused"), left())
        shots().recover(Long.MAX_VALUE)
        assertEquals(mapOf("a.mp4" to "a.mp4 end"), library.stored)
        assertEquals(emptyList<String>(), left())
    }

    @Test fun whatCanNotBeReadIsNeverDeleted() {
        shots().make("a.mp4")
        repeat(4) { KeptShots(File(dir, "unsaved"), library) { null }.recover(Long.MAX_VALUE) }
        assertEquals(listOf("a.mp4.part"), left())
        shots().recover(Long.MAX_VALUE)
        assertEquals(mapOf("a.mp4" to "a.mp4 end"), library.stored)
    }

    @Test fun aNameInUseIsNeverWrittenOver() {
        library.refuses = true
        val s = shots()
        s.finished(s.make("a.jpg", "one end"), "a.jpg")
        s.finished(s.make("a.jpg", "two end"), "a.jpg")
        s.add("a.jpg") { it.write("three end".toByteArray()) }
        s.make("a.jpg", "four end")
        s.recover(Long.MAX_VALUE)
        assertEquals(4, s.waiting.value)
        library.refuses = false
        s.retry()
        assertEquals(setOf("one end", "two end", "three end", "four end"), library.stored.values.toSet())
    }

    @Test fun whatIsBeingMadeNowIsNotTouched() {
        val s = shots()
        val now = s.make("a.mp4", "ha")
        s.recover(now.lastModified())
        assertTrue(now.exists())
    }

    @Test fun aHiddenVideoIsMadeVisibleLater() {
        library.refuses = true
        library.hidden += "7"
        shots().publishLater("7")
        val s = shots()
        s.retry()
        assertEquals(1, s.waiting.value)
        library.refuses = false
        s.retry()
        assertEquals(0, s.waiting.value)
        assertEquals(emptySet<String>(), library.hidden)
        assertEquals(emptyList<String>(), left())
    }

    @Test fun aPhotoThatCanNotBeWrittenAnywhereIsNotCalledKept() {
        library.refuses = true
        val s = shots()
        assertNull(s.add("a.jpg") { throw IOException("full") })
        assertFalse(s.isKept("a.jpg"))
        assertEquals(0, s.waiting.value)
        assertEquals(emptyList<String>(), left())
    }
}
