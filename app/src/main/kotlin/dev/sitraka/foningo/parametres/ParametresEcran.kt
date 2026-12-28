package dev.sitraka.foningo.parametres

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.collapse
import androidx.compose.ui.semantics.expand
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.CustomAccessibilityAction
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.customActions
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.sitraka.foningo.FoningoApp
import dev.sitraka.foningo.R
import dev.sitraka.foningo.actions.Action
import dev.sitraka.foningo.actions.ListeActions
import dev.sitraka.foningo.donnees.TailleTexte
import dev.sitraka.foningo.theme.NomTheme
import dev.sitraka.foningo.theme.ThemeFoningo
import dev.sitraka.foningo.theme.couleursDe
import dev.sitraka.foningo.theme.Typo
import dev.sitraka.foningo.ui.EntreeBarre
import dev.sitraka.foningo.ui.FeuilleChoix
import dev.sitraka.foningo.ui.Icone
import kotlin.math.roundToInt

@Composable
fun ParametresEcran(onRetour: () -> Unit) {
    val couleurs = ThemeFoningo.couleurs
    Column(
        Modifier
            .fillMaxSize()
            .background(couleurs.fond)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState()),
    ) {
        Box(Modifier.size(48.dp).padding(start = 12.dp).clickable(onClick = onRetour), contentAlignment = Alignment.Center) {
            Icone(R.drawable.ic_chevron_left, stringResource(R.string.retour))
        }
        Text(
            text = stringResource(R.string.parametres),
            style = Typo.titreEcran,
            color = couleurs.texte,
            modifier = Modifier.padding(start = 24.dp, top = 8.dp, bottom = 16.dp),
        )
        CarteActions()
        CarteTheme()
        CarteTexte()
        CarteOptions()
        if (AFFICHER_ECHANGE) CarteEchange()
        Box(Modifier.height(32.dp))
    }
}

@Composable
private fun Carte(contenu: @Composable () -> Unit) {
    Column(
        Modifier
            .padding(horizontal = 24.dp, vertical = 8.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(ThemeFoningo.couleurs.carte)
            .padding(horizontal = 20.dp, vertical = 12.dp),
    ) { contenu() }
}

// Rows grow with the text size, so large text is not cut.
// All rows keep the same height, dragging relies on it.
@Composable
private fun hauteurLigne() = 56.dp * LocalDensity.current.fontScale.coerceAtLeast(1f)

// Export and import are hidden for now, the code stays
private const val AFFICHER_ECHANGE = false

// One quiet row: the chosen size is darker, the others are grey.
// With large text the choices move below the label.
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CarteTexte() {
    val couleurs = ThemeFoningo.couleurs
    val reglages = (LocalContext.current.applicationContext as FoningoApp).reglages
    val choisie by reglages.tailleTexte.collectAsState()
    val tailles = listOf(
        TailleTexte.Petit to R.string.taille_petit,
        TailleTexte.Normal to R.string.taille_normal,
        TailleTexte.Grand to R.string.taille_grand,
    )
    Carte {
        FlowRow(
            Modifier.fillMaxWidth().heightIn(min = hauteurLigne()),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                stringResource(R.string.taille_texte),
                style = Typo.item,
                color = couleurs.texte,
                modifier = Modifier.align(Alignment.CenterVertically),
            )
            Row(Modifier.align(Alignment.CenterVertically)) {
                tailles.forEach { (taille, label) ->
                    val actif = taille == choisie
                    Box(
                        Modifier
                            .height(48.dp)
                            .semantics { selected = actif }
                            .clickable(role = Role.RadioButton) { reglages.changerTailleTexte(taille) }
                            .padding(horizontal = 8.dp),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            stringResource(label),
                            style = Typo.secondaire,
                            color = if (actif) couleurs.texte else couleurs.texteSecondaire,
                            fontWeight = if (actif) FontWeight.SemiBold else FontWeight.Normal,
                        )
                    }
                }
            }
        }
    }
}

// Three round swatches, a check on the chosen one
@Composable
private fun CarteTheme() {
    val couleurs = ThemeFoningo.couleurs
    val reglages = (LocalContext.current.applicationContext as FoningoApp).reglages
    val choisi by reglages.theme.collectAsState()
    val themes = listOf(
        NomTheme.BleuPigeon to R.string.theme_bleu_pigeon,
        NomTheme.GrisFonce to R.string.theme_gris_fonce,
        NomTheme.Sombre to R.string.theme_sombre,
    )
    Carte {
        Row(Modifier.fillMaxWidth().height(hauteurLigne()), verticalAlignment = Alignment.CenterVertically) {
            Text(stringResource(R.string.theme), style = Typo.item, color = couleurs.texte, modifier = Modifier.weight(1f))
            themes.forEach { (nom, label) ->
                val pastille = couleursDe(nom)
                val description = stringResource(label)
                Box(
                    Modifier
                        .size(48.dp)
                        .semantics { contentDescription = description; selected = nom == choisi }
                        .clickable(role = Role.RadioButton) { reglages.changerTheme(nom) },
                    contentAlignment = Alignment.Center,
                ) {
                    Box(
                        Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(pastille.fond)
                            .border(if (nom == choisi) 3.dp else 1.5.dp, pastille.icones, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        // Ring = theme accent, inside = card color, so the three stay apart
                        Box(Modifier.size(24.dp).clip(CircleShape).background(pastille.carte), contentAlignment = Alignment.Center) {
                            if (nom == choisi) Icone(R.drawable.ic_check, null, couleur = pastille.icones)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CarteActions() {
    val couleurs = ThemeFoningo.couleurs
    val reglages = (LocalContext.current.applicationContext as FoningoApp).reglages
    val liste by reglages.actions.collectAsState()
    val hauteur = hauteurLigne()
    val hauteurPx = with(LocalDensity.current) { hauteur.toPx() }

    // Row being dragged and how far it moved; the list changes when the finger lifts
    var enDeplacement by remember { mutableStateOf<Int?>(null) }
    var decalage by remember { mutableFloatStateOf(0f) }

    // Thick separator after the 4th switched-on action: the favorites
    val finFavorites = liste.ordre.withIndex().filter { it.value in liste.actives }
        .getOrNull(ListeActions.NB_FAVORITES - 1)?.index

    Carte {
        Row(Modifier.fillMaxWidth().heightIn(min = 40.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(stringResource(R.string.actions_titre), style = Typo.secondaire, color = couleurs.texteSecondaire, modifier = Modifier.weight(1f))
            Text(stringResource(R.string.glisser), style = Typo.labelAction, color = couleurs.texteSecondaire)
        }
        liste.ordre.forEachIndexed { index, action ->
            val indexActuel by rememberUpdatedState(index)
            val listeActuelle by rememberUpdatedState(liste)
            val glisse = enDeplacement == index
            LigneAction(
                action = action,
                active = action in liste.actives,
                separateurEpais = index == finFavorites,
                dernier = index == liste.ordre.lastIndex,
                modifier = Modifier.graphicsLayer {
                    translationY = if (glisse) decalage else 0f
                    shadowElevation = if (glisse) 12f else 0f
                },
                poignee = Modifier.pointerInput(action, hauteurPx) {
                    detectDragGestures(
                        onDragStart = { enDeplacement = indexActuel; decalage = 0f },
                        onDrag = { change, delta -> change.consume(); decalage += delta.y },
                        onDragEnd = {
                            val de = indexActuel
                            val vers = (de + (decalage / hauteurPx).roundToInt()).coerceIn(0, listeActuelle.ordre.lastIndex)
                            reglages.changerActions(listeActuelle.deplacer(de, vers))
                            enDeplacement = null
                            decalage = 0f
                        },
                        onDragCancel = { enDeplacement = null; decalage = 0f },
                    )
                },
                onBasculer = { reglages.changerActions(liste.basculer(action)) },
                onMonter = { reglages.changerActions(liste.deplacer(index, index - 1)) },
                onDescendre = { reglages.changerActions(liste.deplacer(index, index + 1)) },
            )
        }
    }
}

@Composable
private fun LigneAction(
    action: Action,
    active: Boolean,
    separateurEpais: Boolean,
    dernier: Boolean,
    modifier: Modifier,
    poignee: Modifier,
    onBasculer: () -> Unit,
    onMonter: () -> Unit,
    onDescendre: () -> Unit,
) {
    val couleurs = ThemeFoningo.couleurs
    val nom = stringResource(action.label)
    val monter = stringResource(R.string.monter)
    val descendre = stringResource(R.string.descendre)
    Box(modifier.fillMaxWidth().height(hauteurLigne()).background(couleurs.carte)) {
        Row(
            Modifier
                .fillMaxWidth()
                .height(hauteurLigne())
                .semantics {
                    // Moving without dragging, for TalkBack
                    customActions = listOf(
                        CustomAccessibilityAction(monter) { onMonter(); true },
                        CustomAccessibilityAction(descendre) { onDescendre(); true },
                    )
                },
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icone(action.icone, null)
            Text(nom, style = Typo.item, color = couleurs.texte, modifier = Modifier.weight(1f).padding(start = 16.dp))
            Box(poignee.size(48.dp), contentAlignment = Alignment.Center) {
                Icone(R.drawable.ic_drag_indicator, stringResource(R.string.deplacer))
            }
            Switch(
                checked = active,
                onCheckedChange = { onBasculer() },
                modifier = Modifier.semantics { contentDescription = nom },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = couleurs.fond,
                    checkedTrackColor = couleurs.icones,
                    checkedBorderColor = couleurs.icones,
                    uncheckedThumbColor = couleurs.fond,
                    uncheckedTrackColor = couleurs.bordure,
                    uncheckedBorderColor = couleurs.bordure,
                ),
            )
        }
        if (!dernier) {
            Box(
                Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .height(if (separateurEpais) 3.dp else 1.dp)
                    .background(couleurs.bordure),
            )
        }
    }
}

// Closed accordion: simple switches, no handle
@Composable
private fun CarteOptions() {
    var ouvert by rememberSaveable { mutableStateOf(false) }
    val reglages = (LocalContext.current.applicationContext as FoningoApp).reglages
    val archiver by reglages.archiverApresAction.collectAsState()
    val recents by reglages.recents.collectAsState()
    val ouvrirSurPrets by reglages.ouvrirSurPrets.collectAsState()
    Carte {
        Row(
            Modifier
                .fillMaxWidth()
                .height(hauteurLigne())
                // Tells TalkBack if the section is open or closed
                .semantics {
                    if (ouvert) collapse { ouvert = false; true } else expand { ouvert = true; true }
                }
                .clickable(role = Role.Button) { ouvert = !ouvert },
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                stringResource(R.string.options_avancees),
                style = Typo.item,
                color = ThemeFoningo.couleurs.texte,
                modifier = Modifier.weight(1f),
            )
            // Same chevron as the back button, turned down or up
            Icone(R.drawable.ic_chevron_left, null, Modifier.rotate(if (ouvert) 90f else -90f))
        }
        if (ouvert) {
            LigneInterrupteur(R.drawable.ic_description, R.string.ouvrir_sur_prets, ouvrirSurPrets, reglages::changerOuvrirSurPrets)
            LigneInterrupteur(R.drawable.ic_archive, R.string.archive_apres_action, archiver, reglages::changerArchiverApresAction)
            LigneInterrupteur(R.drawable.ic_history, R.string.recents, recents, reglages::changerRecents)
        }
    }
}

@Composable
private fun LigneInterrupteur(icone: Int, label: Int, actif: Boolean, onChange: (Boolean) -> Unit) {
    val couleurs = ThemeFoningo.couleurs
    val nom = stringResource(label)
    Row(Modifier.fillMaxWidth().height(hauteurLigne()), verticalAlignment = Alignment.CenterVertically) {
        Icone(icone, null)
        Text(nom, style = Typo.item, color = couleurs.texte, modifier = Modifier.weight(1f).padding(start = 16.dp))
        Switch(
            checked = actif,
            onCheckedChange = onChange,
            modifier = Modifier.semantics { contentDescription = nom },
            colors = SwitchDefaults.colors(
                checkedThumbColor = couleurs.fond,
                checkedTrackColor = couleurs.icones,
                checkedBorderColor = couleurs.icones,
                uncheckedThumbColor = couleurs.fond,
                uncheckedTrackColor = couleurs.bordure,
                uncheckedBorderColor = couleurs.bordure,
            ),
        )
    }
}

// Export asks the format in a sheet, then where to put the file
@Composable
private fun CarteEchange() {
    val (exporter, importer) = rememberEchange()
    var choixFormat by remember { mutableStateOf(false) }
    Carte {
        LigneBouton(R.drawable.ic_ios_share, R.string.exporter) { choixFormat = true }
        LigneBouton(R.drawable.ic_description, R.string.importer, importer)
    }
    if (choixFormat) {
        FeuilleChoix(
            listOf(
                EntreeBarre(0, R.string.export_markdown) { exporter(Format.Markdown) },
                EntreeBarre(0, R.string.export_texte) { exporter(Format.Texte) },
                EntreeBarre(0, R.string.export_json) { exporter(Format.Json) },
            ),
            onFermer = { choixFormat = false },
        )
    }
}

@Composable
private fun LigneBouton(icone: Int, label: Int, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().height(hauteurLigne()).clickable(role = Role.Button, onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icone(icone, null)
        Text(stringResource(label), style = Typo.item, color = ThemeFoningo.couleurs.texte, modifier = Modifier.padding(start = 16.dp))
    }
}
