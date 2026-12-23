package dev.sitraka.foningo.nouveau

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.sitraka.foningo.theme.ThemeFoningo
import dev.sitraka.foningo.theme.Typo

// Empty editor for now, text input comes with ticket 2
@Composable
fun NouveauEcran() {
    val couleurs = ThemeFoningo.couleurs
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(couleurs.fond)
            .safeDrawingPadding(),
    ) {
        Text(
            text = "Foningo",
            style = Typo.titreEcran,
            color = couleurs.texte,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
                .align(Alignment.TopCenter),
        )
    }
}
