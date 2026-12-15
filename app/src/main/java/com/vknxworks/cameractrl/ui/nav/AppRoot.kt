package com.vknxworks.cameractrl.ui.nav
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.Box

import com.vknxworks.cameractrl.ui.theme.pulseBackground
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.vknxworks.cameractrl.ui.camera.CameraScreen
import com.vknxworks.cameractrl.ui.camera.ModesScreen
import com.vknxworks.cameractrl.ui.settings.SettingsScreen
import com.vknxworks.cameractrl.ui.settings.YouScreen

/** No tabs: the camera fills the screen; modes, You and Settings open on top of it. */
@Composable
fun AppRoot() {
    val navController = rememberNavController()
    val navigator = remember(navController) { Navigator(navController) }
    CompositionLocalProvider(LocalNavigator provides navigator) {
        Surface(Modifier.fillMaxSize().pulseBackground(), color = androidx.compose.ui.graphics.Color.Transparent, contentColor = androidx.compose.material3.MaterialTheme.colorScheme.onBackground) {
            // The viewfinder runs edge to edge; the other screens keep clear of side navigation buttons and the cutout.
            NavHost(navController, startDestination = CameraRoute) {
                composable<CameraRoute> { CameraScreen() }
                composable<ModesRoute> { Box(Modifier.windowInsetsPadding(sideInsets())) { ModesScreen() } }
                composable<YouRoute> { Box(Modifier.windowInsetsPadding(sideInsets())) { YouScreen() } }
                composable<SettingsRoute> { Box(Modifier.windowInsetsPadding(sideInsets())) { SettingsScreen() } }
            }
        }
    }
}

/**
 * Sideways, the navigation buttons and the camera cutout sit at the left or right edge: the screens keep clear of
 * them (the background still runs edge to edge).
 */
@Composable
private fun sideInsets(): androidx.compose.foundation.layout.WindowInsets =
    androidx.compose.foundation.layout.WindowInsets.navigationBars.union(androidx.compose.foundation.layout.WindowInsets.displayCutout)
        .only(androidx.compose.foundation.layout.WindowInsetsSides.Horizontal)
