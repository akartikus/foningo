package dev.sitraka.foningo.theme

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LocalCouleurs = staticCompositionLocalOf { couleursDe(NomTheme.BleuPigeon) }

object ThemeFoningo {
    val couleurs: Couleurs
        @Composable get() = LocalCouleurs.current
}

@Composable
fun ThemeFoningo(nom: NomTheme, contenu: @Composable () -> Unit) {
    val view = LocalView.current
    // Status bar icons must stay readable on the chosen background
    SideEffect {
        val window = (view.context as Activity).window
        WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = nom != NomTheme.Sombre
    }
    CompositionLocalProvider(LocalCouleurs provides couleursDe(nom), content = contenu)
}
