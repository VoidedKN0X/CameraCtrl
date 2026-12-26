package com.vknxworks.cameractrl

import java.io.IOException
import android.content.Context
import com.vknxworks.cameractrl.camera.KeptShots
import com.vknxworks.cameractrl.camera.Saver
import com.vknxworks.cameractrl.data.lock.LockVault
import com.vknxworks.cameractrl.data.settings.SettingsRepository
import com.vknxworks.cameractrl.interval.IntervalRunner
import com.vknxworks.cameractrl.ui.lock.AppLock
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

/** Manual dependency container; one per process. */
class AppContainer(val context: Context) {
    /** Background work that outlives a screen. A failure there must never close the app. */
    val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Main + CoroutineExceptionHandler { _, _ -> })

    val settings = SettingsRepository(context, appScope)

    /** The app lock's PIN and fingerprint key (the shared Ctrl series lock). */
    val vault = LockVault(context, "cameractrl")

    /** Interval shooting and timelapses, which go on in a foreground service while the screen is dimmed or off. */
    val interval by lazy { IntervalRunner(context, appScope) }

    /** Photos and videos that couldn't be put in the library yet. */
    val kept = KeptShots(File(context.noBackupFilesDir, "unsaved"), Saver.library(context), Saver::whole)

    init {
        AppLock.onLocked = { onLocked() }
        val startedAt = System.currentTimeMillis()
        appScope.launch(Dispatchers.IO) { recoverShots(startedAt) }
    }

    /**
     * What an earlier run left behind: a night shot or timelapse that was finished goes to the library after all, one
     * the app was closed in the middle of can't be opened by anything and is deleted (it can be large).
     */
    private fun recoverShots(startedAt: Long) {
        runCatching {
            val cache = context.cacheDir.listFiles().orEmpty()
            cache.filter { it.name == "prepare.mp4" && it.lastModified() < startedAt }.forEach { it.delete() }
            // Where versions before 0.11.6 put them together.
            kept.recover(startedAt, cache.filter { f ->
                f.name.startsWith("night-") && f.name.endsWith(".jpg") || f.name.startsWith("CTRL_") && f.name.endsWith("_TIMELAPSE.mp4")
            })
        }
    }

    /** Tries again to put in the library what couldn't be put there before. */
    fun retryKept() {
        appScope.launch(Dispatchers.IO) { runCatching { kept.retry() } }
    }

    /** A complete video that couldn't be made visible in the library: tried again later. */
    fun publishLater(id: String) {
        appScope.launch(Dispatchers.IO) { kept.publishLater(id) }
    }

    suspend fun enableLock(pin: String) {
        AppLock.markUnlocked()
        withContext(Dispatchers.Default) { vault.setUp(pin) }
    }

    /** After the PIN was confirmed. Nothing is sealed with the lock here. Throws, still on, when it can't or the app locked. */
    fun disableLock() = vault.turnOff()

    /**
     * The key behind the PIN can't be used any more and the fingerprint doesn't open the lock either. Unlike "Forgot
     * PIN?" everything stays: nothing here is encrypted with that key. The old lock stays until [pin] is saved, so cut
     * off before that, this can be done again.
     */
    suspend fun replaceLostLock(pin: String): Unit = withContext(Dispatchers.Default) { vault.setUp(pin) }

    /**
     * "Forgot PIN?": the PIN can't be recovered, so CameraCtrl's settings are reset and the lock turned off.
     * Photos and videos you took are in your library and aren't touched.
     * False when the settings can't be cleared: the lock stays on then.
     */
    suspend fun forgetEverything(): Boolean {
        try {
            settings.safe.wipe()
        } catch (_: IOException) {
            return false
        }
        // The lock last; when that can't be saved it stays on.
        try {
            vault.disable()
        } catch (_: java.io.IOException) {
            return false
        }
        AppLock.markUnlocked()
        return true
    }

    fun onLocked() {
        vault.close()
    }

    fun onUnlocked() {
        AppLock.markUnlocked()
    }
}

val Context.container: AppContainer
    get() = (applicationContext as CameraCtrlApp).container