package dev.sitraka.foningo.ui

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.sitraka.foningo.theme.ThemeFoningo

// description = null only when a visible label already says it
@Composable
fun Icone(
    @DrawableRes id: Int,
    description: String?,
    modifier: Modifier = Modifier,
    taille: Dp = 24.dp,
    couleur: Color = ThemeFoningo.couleurs.icones,
) {
    Icon(painterResource(id), description, modifier.size(taille), tint = couleur)
}
