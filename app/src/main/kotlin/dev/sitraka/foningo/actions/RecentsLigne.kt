package dev.sitraka.foningo.actions

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.sitraka.foningo.donnees.Destination
import dev.sitraka.foningo.theme.ThemeFoningo
import dev.sitraka.foningo.theme.Typo
import dev.sitraka.foningo.ui.Icone

// Places used before: a generic icon, the name under it, no title. One tap sends there.
@Composable
fun RecentsLigne(destinations: List<Destination>, onChoix: (Action, String) -> Unit, modifier: Modifier = Modifier) {
    val couleurs = ThemeFoningo.couleurs
    Row(modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        destinations.forEach { destination ->
            val action = Action.entries.firstOrNull { it.name == destination.action } ?: return@forEach
            Column(
                modifier = Modifier
                    .width(76.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onChoix(action, destination.cle) },
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Box(
                    Modifier.size(64.dp).border(1.dp, couleurs.bordure, CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Icone(action.icone, null, taille = 28.dp)
                }
                Text(
                    text = destination.nom,
                    style = Typo.labelAction,
                    color = couleurs.texte,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 6.dp),
                )
            }
        }
    }
}
