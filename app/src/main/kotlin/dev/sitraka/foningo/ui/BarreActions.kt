package dev.sitraka.foningo.ui

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import dev.sitraka.foningo.theme.ThemeFoningo
import dev.sitraka.foningo.theme.Typo

class EntreeBarre(
    @DrawableRes val icone: Int,
    @StringRes val label: Int,
    val onClick: () -> Unit,
)

// Five labels side by side do not fit above this text size
private const val ECHELLE_MAX = 1.3f

// Thin bar at the bottom: icon with label under it, light separator above
@Composable
fun BarreActions(entrees: List<EntreeBarre>, modifier: Modifier = Modifier) {
    val couleurs = ThemeFoningo.couleurs
    Column(modifier.fillMaxWidth().background(couleurs.barre)) {
        Box(Modifier.fillMaxWidth().height(1.dp).background(couleurs.bordure))
        Row(
            modifier = Modifier.fillMaxWidth().heightIn(min = 64.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            entrees.forEach { entree ->
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 64.dp)
                        .clickable(onClick = entree.onClick)
                        .padding(top = 10.dp, bottom = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    // The label is visible, so the icon needs no description of its own
                    Icone(entree.icone, null)
                    CompositionLocalProvider(LocalDensity provides densiteBarre()) {
                        Text(
                            text = stringResource(entree.label),
                            style = Typo.labelAction,
                            color = couleurs.texte,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(top = 4.dp),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun densiteBarre(): Density {
    val actuelle = LocalDensity.current
    if (actuelle.fontScale <= ECHELLE_MAX) return actuelle
    return Density(actuelle.density, ECHELLE_MAX)
}
