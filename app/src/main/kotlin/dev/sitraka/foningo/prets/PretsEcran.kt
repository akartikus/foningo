package dev.sitraka.foningo.prets

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.platform.LocalContext
import dev.sitraka.foningo.FoningoApp
import dev.sitraka.foningo.R
import dev.sitraka.foningo.donnees.Element
import dev.sitraka.foningo.theme.ThemeFoningo
import dev.sitraka.foningo.theme.Typo
import dev.sitraka.foningo.ui.Bandeau
import dev.sitraka.foningo.ui.Icone
import dev.sitraka.foningo.ui.MenuPlus

@Composable
fun PretsEcran(
    onElement: (Long) -> Unit,
    onNouveau: () -> Unit,
    onArchive: () -> Unit,
    onParametres: () -> Unit,
) {
    val vm: PretsViewModel = viewModel()
    val couleurs = ThemeFoningo.couleurs
    val elements by vm.elements.collectAsState()
    val requete by vm.requete.collectAsState()
    val vide by vm.vide.collectAsState()
    val champ = rememberTextFieldState(requete)

    LaunchedEffect(Unit) { snapshotFlow { champ.text.toString() }.collect { vm.rechercher(it) } }

    Box(Modifier.fillMaxSize().background(couleurs.fond).safeDrawingPadding()) {
        Column(Modifier.fillMaxSize()) {
            Row(Modifier.fillMaxWidth().padding(end = 12.dp), horizontalArrangement = Arrangement.End) {
                MenuPlus(onArchive, onParametres)
            }
            Column(Modifier.padding(horizontal = 24.dp)) {
                Text(stringResource(R.string.prets), style = Typo.titreEcran, color = couleurs.texte)
                val liste = elements
                if (!liste.isNullOrEmpty()) {
                    Text(
                        text = pluralStringResource(R.plurals.elements, liste.size, liste.size),
                        style = Typo.secondaire,
                        color = couleurs.texteSecondaire,
                    )
                }
                // Nothing to search when empty. Stays while a search is typed.
                if (vide == false || champ.text.isNotEmpty()) {
                    Spacer(Modifier.height(16.dp))
                    Recherche(champ)
                }
            }
            Spacer(Modifier.height(16.dp))
            Contenu(elements, requete.isNotBlank(), onElement, vm::archiver, vm::supprimer)
        }
        val message by (LocalContext.current.applicationContext as FoningoApp).annulations.message.collectAsState()
        val annulations = (LocalContext.current.applicationContext as FoningoApp).annulations
        Bandeau(message, onFin = annulations::effacer, modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 88.dp))
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp)
                .size(64.dp)
                .clip(CircleShape)
                .background(couleurs.icones)
                .clickable(onClick = onNouveau),
            contentAlignment = Alignment.Center,
        ) {
            Icone(R.drawable.ic_add, stringResource(R.string.nouvel_element), taille = 32.dp, couleur = couleurs.fond)
        }
    }
}

@Composable
private fun Recherche(champ: TextFieldState) {
    val couleurs = ThemeFoningo.couleurs
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp)
            .clip(RoundedCornerShape(26.dp))
            .background(couleurs.carte)
            .padding(horizontal = 18.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icone(R.drawable.ic_search, null)
        Box(Modifier.padding(start = 12.dp)) {
            BasicTextField(
                state = champ,
                lineLimits = TextFieldLineLimits.SingleLine,
                textStyle = Typo.item.copy(color = couleurs.texte),
                cursorBrush = SolidColor(couleurs.texte),
                modifier = Modifier.fillMaxWidth(),
                decorator = { interne ->
                    if (champ.text.isEmpty()) {
                        Text(stringResource(R.string.rechercher), style = Typo.item, color = couleurs.texteSecondaire)
                    }
                    interne()
                },
            )
        }
    }
}

@Composable
private fun Contenu(
    elements: List<Element>?,
    enRecherche: Boolean,
    onElement: (Long) -> Unit,
    onArchiver: (Element) -> Unit,
    onSupprimer: (Element) -> Unit,
) {
    when {
        elements == null -> Unit
        elements.isEmpty() -> EtatVide(
            icone = if (enRecherche) R.drawable.ic_search else R.drawable.ic_pigeon_trait,
            texte = stringResource(if (enRecherche) R.string.aucun_resultat else R.string.prets_vide),
            // The drawing is larger than a plain icon
            taille = if (enRecherche) 40.dp else 160.dp,
        )
        else -> LazyColumn(
            modifier = Modifier.fillMaxSize(),
            // Room at the bottom so the round button never hides the last item
            contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 112.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(elements, key = { it.id }) { element ->
                ElementBalayable(
                    element = element,
                    onOuvrir = { onElement(element.id) },
                    debut = Geste(R.drawable.ic_archive, R.string.archiver) { onArchiver(element) },
                    fin = Geste(R.drawable.ic_delete, R.string.supprimer, danger = true) { onSupprimer(element) },
                )
            }
        }
    }
}

// Empty screen: one icon, three words at most
@Composable
fun EtatVide(icone: Int, texte: String, taille: Dp = 40.dp) {
    val couleurs = ThemeFoningo.couleurs
    Column(
        modifier = Modifier.fillMaxSize().padding(bottom = 112.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icone(icone, null, taille = taille)
        Text(texte, style = Typo.item, color = couleurs.texteSecondaire, modifier = Modifier.padding(top = 12.dp))
    }
}
