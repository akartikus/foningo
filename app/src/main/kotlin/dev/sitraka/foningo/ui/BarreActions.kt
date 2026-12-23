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
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import dev.sitraka.foningo.theme.ThemeFoningo
import dev.sitraka.foningo.theme.Typo

class EntreeBarre(
    @DrawableRes val icone: Int,
    @StringRes val label: Int,
    val onClick: () -> Unit,
)

// Thin bar at the bottom: icon with label under it, light separator above
@Composable
fun BarreActions(entrees: List<EntreeBarre>, modifier: Modifier = Modifier) {
    val couleurs = ThemeFoningo.couleurs
    Column(modifier.fillMaxWidth().background(couleurs.barre)) {
        Box(Modifier.fillMaxWidth().height(1.dp).background(couleurs.bordure))
        Row(
            modifier = Modifier.fillMaxWidth().height(64.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            entrees.forEach { entree ->
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .height(64.dp)
                        .clickable(onClick = entree.onClick)
                        .padding(top = 10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    // The label is visible, so the icon needs no description of its own
                    Icone(entree.icone, null)
                    Text(
                        text = stringResource(entree.label),
                        style = Typo.labelAction,
                        color = couleurs.texte,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }
            }
        }
    }
}
