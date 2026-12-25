package com.vknxworks.cameractrl.camera

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.io.File
import java.io.OutputStream

/** The phone's library, as far as [KeptShots] needs it. A photo or video in it has an id (its address). */
interface Library {
    /** Puts a photo or video in the library, whole and visible, or returns null and leaves nothing of it behind. */
    fun add(name: String, write: (OutputStream) -> Unit): String?

    /** The id of [name] when CameraCtrl put it there before, visible and with exactly the contents of [file]. */
    fun find(name: String, file: File): String?

    /** Makes one that is complete but still hidden visible. True when there's nothing left to do (also when it's gone). */
    fun publish(id: String): Boolean
}

/**
 * Photos and videos that are finished but couldn't be put in the library, for example because the storage was full:
 * they stay in [dir], in CameraCtrl's own storage, until they are. Tried again at every start and return to the app,
 * and when you ask for it. Nothing here is ever deleted before it's in the library.
 *
 * Something still being made is there as "<name>.part" ([part]). If the app was closed meanwhile it stays behind;
 * [recover] keeps what turns out to be whole. The rest is only deleted when it was cut off at two starts, and what can't
 * be read (then [whole] says null) never is.
 *
 * Everything here does disk work: call it from a background thread.
 */
class KeptShots(private val dir: File, private val library: Library, private val whole: (File) -> Boolean?) {
    private val hidden = File(dir, "hidden.txt")
    private val _waiting = MutableStateFlow(0)

    /** How many photos and videos aren't in the library yet. */
    val waiting: StateFlow<Int> = _waiting

    /** Where the photo or video [name] is put together. */
    fun part(name: String): File {
        dir.mkdirs()
        return File(dir, name + PART)
    }

    /** [part] is finished: into the library, or kept. Its id in the library, or null (then it's in [waiting]). */
    @Synchronized
    fun finished(part: File, name: String): String? {
        dir.mkdirs()
        val file = free(name)
        // Even if this fails the file stays, and [recover] finds it whole.
        val kept = if (part.renameTo(file)) file else part
        return save(kept, file.name).also { count() }
    }

    /** Puts [name] in the library, or keeps it when that fails. Its id, or null; [isKept] tells the two failures apart. */
    fun add(name: String, write: (OutputStream) -> Unit): String? {
        library.add(name, write)?.let { return it }
        val part = part(name)
        runCatching {
            part.outputStream().use {
                write(it)
                it.fd.sync()
            }
        }.onFailure {
            part.delete()
            return null
        }
        synchronized(this) {
            part.renameTo(free(name))
            count()
        }
        return null
    }

    fun isKept(name: String): Boolean = File(dir, name).exists()

    /** [id] is complete but couldn't be made visible. Android deletes such an entry after a week, so it's tried again. */
    @Synchronized
    fun publishLater(id: String) {
        remember(hiddenIds() + id)
        count()
    }

    /** Tries everything again. */
    @Synchronized
    fun retry() {
        val ids = hiddenIds()
        if (ids.isNotEmpty()) remember(ids.filterNot(library::publish))
        files().forEach { save(it, it.name) }
        count()
    }

    /**
     * At the start of the app: what an earlier run left behind, in [dir] and among [others] (where earlier versions put
     * things together). Only what was last written before [startedAt], so nothing being made now is touched.
     */
    @Synchronized
    fun recover(startedAt: Long, others: List<File> = emptyList()) {
        val parts = dir.listFiles().orEmpty().filter { it.name.endsWith(PART) || it.name.endsWith(REFUSED) }
        for (file in parts + others) {
            if (!file.isFile || file.lastModified() >= startedAt) continue
            dir.mkdirs()
            val name = file.name.removeSuffix(PART).removeSuffix(REFUSED).removePrefix("night-")
            val finished = whole(file) ?: continue
            if (finished) file.renameTo(free(name))
            else if (file.name.endsWith(REFUSED)) file.delete()
            else File(dir, name + REFUSED).let { if (!it.exists()) file.renameTo(it) }
        }
        retry()
    }

    private fun save(file: File, name: String): String? {
        // The app can have been closed between saving a photo and removing it here.
        val id = library.find(name, file) ?: library.add(name) { out -> file.inputStream().use { it.copyTo(out) } } ?: return null
        file.delete()
        return id
    }

    /** Where [name] is kept: never over another one. */
    private fun free(name: String): File {
        var file = File(dir, name)
        var n = 2
        while (file.exists()) file = File(dir, name.substringBeforeLast('.') + "-" + n++ + "." + name.substringAfterLast('.'))
        return file
    }

    private fun files() = dir.listFiles().orEmpty().filter { it.isFile && it != hidden && !it.name.endsWith(PART) && !it.name.endsWith(REFUSED) && it.name != hidden.name + ".tmp" }.sortedBy { it.name }

    private fun count() {
        _waiting.value = files().size + hiddenIds().size
    }

    private fun hiddenIds(): List<String> = runCatching { hidden.readLines().filter { it.isNotBlank() } }.getOrDefault(emptyList())

    private fun remember(ids: List<String>) {
        runCatching {
            if (ids.isEmpty()) {
                hidden.delete()
                return
            }
            dir.mkdirs()
            val tmp = File(dir, hidden.name + ".tmp")
            tmp.writeText(ids.distinct().joinToString("\n"))
            tmp.renameTo(hidden)
        }
    }

    private companion object {
        const val PART = ".part"
        /** It was cut off, seen at one start; it gets another chance at the next. */
        const val REFUSED = ".refused"
    }
}
