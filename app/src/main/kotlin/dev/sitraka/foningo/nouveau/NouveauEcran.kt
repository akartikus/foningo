package dev.sitraka.foningo.nouveau

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.ViewModelProvider
import dev.sitraka.foningo.R
import dev.sitraka.foningo.theme.ThemeFoningo
import dev.sitraka.foningo.theme.Typo
import dev.sitraka.foningo.actions.BarreEnvoi
import dev.sitraka.foningo.actions.rememberEnvoiElement
import dev.sitraka.foningo.ui.Bandeau
import dev.sitraka.foningo.ui.EnTete
import dev.sitraka.foningo.ui.Message

// idElement: item to edit, or 0 for a blank page
@Composable
fun NouveauEcran(
    idElement: Long,
    visite: Long,
    onRetour: () -> Unit,
    onApresAction: () -> Unit,
    onArchive: () -> Unit,
    onParametres: () -> Unit,
) {
    val vm: NouveauViewModel = viewModel(
        key = "nouveau-$idElement-$visite",
        factory = viewModelFactory {
            initializer {
                val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]!!
                NouveauViewModel(app, createSavedStateHandle(), idElement)
            }
        },
    )
    val couleurs = ThemeFoningo.couleurs
    val champ = rememberTextFieldState()
    val focus = remember { FocusRequester() }
    val pret by vm.pret.collectAsState()
    val sauve by vm.sauve.collectAsState()
    val texte by vm.texte.collectAsState()
    var message by remember { mutableStateOf<Message?>(null) }

    // Fill the field once the saved text is loaded, then raise the keyboard
    LaunchedEffect(pret) {
        if (pret) {
            champ.setTextAndPlaceCursorAtEnd(vm.texte.value)
            focus.requestFocus()
        }
    }
    LaunchedEffect(pret) {
        if (pret) snapshotFlow { champ.text.toString() }.collect { vm.saisir(it) }
    }

    val envoyer = rememberEnvoiElement(
        idElement = { vm.idCourant },
        onArchive = onApresAction,
        onMessage = { message = Message(it) },
        onTransforme = { nouveau ->
            val ancien = champ.text.toString()
            champ.setTextAndPlaceCursorAtEnd(nouveau)
            message = Message(R.string.transforme) { champ.setTextAndPlaceCursorAtEnd(ancien) }
        },
    )

    val retour = {
        vm.quitter()
        onRetour()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(couleurs.fond)
            .safeDrawingPadding(),
    ) {
        EnTete(onRetour = retour, onArchive = onArchive, onParametres = onParametres, avecPigeon = true)
        Column(modifier = Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState())) {
        Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 12.dp)) {
            BasicTextField(
                state = champ,
                textStyle = Typo.texteSaisi.copy(color = couleurs.texte),
                cursorBrush = SolidColor(couleurs.texte),
                modifier = Modifier.fillMaxWidth().focusRequester(focus),
                decorator = { champInterne ->
                    if (champ.text.isEmpty()) {
                        Text(
                            text = stringResource(R.string.nouveau_indice),
                            style = Typo.texteSaisi,
                            color = couleurs.texteSecondaire,
                        )
                    }
                    champInterne()
                },
            )
        }
        if (texte.isNotBlank()) {
            val mots = pluralStringResource(R.plurals.mots, compterMots(texte), compterMots(texte))
            val etat = stringResource(if (sauve) R.string.sauve else R.string.en_cours)
            Text(
                text = stringResource(R.string.compteur, mots, etat),
                style = Typo.secondaire,
                color = couleurs.texteSecondaire,
                modifier = Modifier.padding(horizontal = 24.dp),
            )
        }
        }
        Bandeau(message, onFin = { message = null })
        if (texte.isNotBlank()) {
            BarreEnvoi(texte = texte, envoyer = envoyer)
        }
    }
}
