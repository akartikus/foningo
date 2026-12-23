package dev.sitraka.foningo.prets

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.sitraka.foningo.R
import dev.sitraka.foningo.donnees.Element
import dev.sitraka.foningo.theme.ThemeFoningo
import dev.sitraka.foningo.theme.Typo
import dev.sitraka.foningo.ui.Icone

// What a swipe does: icon and name shown behind the card, then the action
// danger = red icon, for deleting
class Geste(@DrawableRes val icone: Int, @StringRes val label: Int, val danger: Boolean = false, val onFait: () -> Unit)

// An item of Prets or Archive. Swipe right = debut, swipe left = fin.
@Composable
fun ElementBalayable(element: Element, onOuvrir: () -> Unit, debut: Geste, fin: Geste) {
    val couleurs = ThemeFoningo.couleurs
    val nomDebut = stringResource(debut.label)
    val nomFin = stringResource(fin.label)
    val etat = rememberSwipeToDismissBoxState(
        confirmValueChange = {
            when (it) {
                SwipeToDismissBoxValue.StartToEnd -> { debut.onFait(); true }
                SwipeToDismissBoxValue.EndToStart -> { fin.onFait(); true }
                SwipeToDismissBoxValue.Settled -> false
            }
        },
    )
    SwipeToDismissBox(
        state = etat,
        modifier = Modifier.semantics {
            // The swipe is not reachable with TalkBack: same gestures as actions
            customActions = listOf(
                CustomAccessibilityAction(nomDebut) { debut.onFait(); true },
                CustomAccessibilityAction(nomFin) { fin.onFait(); true },
            )
        },
        backgroundContent = {
            val versLaDroite = etat.dismissDirection == SwipeToDismissBoxValue.StartToEnd
            val geste = if (versLaDroite) debut else fin
            Box(
                Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(16.dp))
                    .background(couleurs.barre)
                    .padding(horizontal = 24.dp),
                contentAlignment = if (versLaDroite) Alignment.CenterStart else Alignment.CenterEnd,
            ) {
                Icone(
                    geste.icone,
                    stringResource(geste.label),
                    couleur = if (geste.danger) couleurs.danger else couleurs.icones,
                )
            }
        },
    ) {
        Carte(element, onOuvrir)
    }
}

@Composable
private fun Carte(element: Element, onOuvrir: () -> Unit) {
    val couleurs = ThemeFoningo.couleurs
    val icone = when (typeDe(element.texte)) {
        TypeElement.Lien -> R.drawable.ic_link
        TypeElement.Idee -> R.drawable.ic_lightbulb
        TypeElement.Note -> R.drawable.ic_description
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(couleurs.carte)
            .clickable(onClick = onOuvrir)
            .padding(horizontal = 18.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icone(icone, null)
        Text(
            text = titreDe(element.texte),
            style = Typo.item,
            color = couleurs.texte,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(start = 18.dp),
        )
    }
}
