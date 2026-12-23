package dev.sitraka.foningo.actions

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.lifecycle.ViewModelProvider
import dev.sitraka.foningo.FoningoApp
import dev.sitraka.foningo.R
import dev.sitraka.foningo.theme.ThemeFoningo
import dev.sitraka.foningo.theme.Typo
import dev.sitraka.foningo.ui.Bandeau
import dev.sitraka.foningo.ui.EnTete
import dev.sitraka.foningo.ui.Message
import dev.sitraka.foningo.ui.Icone

@Composable
fun ActionsEcran(
    idElement: Long,
    onRetour: () -> Unit,
    onModifier: () -> Unit,
    onApresAction: () -> Unit,
    onArchive: () -> Unit,
    onParametres: () -> Unit,
) {
    val vm: ActionsViewModel = viewModel(
        key = "actions-$idElement",
        factory = viewModelFactory {
            initializer {
                ActionsViewModel(this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]!!, idElement)
            }
        },
    )
    val element by vm.element.collectAsState()
    val couleurs = ThemeFoningo.couleurs
    val contexte = LocalContext.current
    val texte = element?.texte.orEmpty()
    var message by remember { mutableStateOf<Message?>(null) }
    val recents by vm.recents.collectAsState()
    val montrerRecents by (contexte.applicationContext as FoningoApp).reglages.recents.collectAsState()
    val envoyer = rememberEnvoiElement(
        idElement = { idElement },
        onArchive = onApresAction,
        onMessage = { message = Message(it) },
        onTransforme = { nouveau ->
            val ancien = texte
            vm.remplacerTexte(nouveau)
            message = Message(R.string.transforme) { vm.remplacerTexte(ancien) }
        },
    )

    Column(Modifier.fillMaxSize().background(couleurs.fond).safeDrawingPadding()) {
        EnTete(onRetour = onRetour, onArchive = onArchive, onParametres = onParametres)
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 12.dp),
        ) {
            Text(texte, style = Typo.texteSaisi, color = couleurs.texte)
            Row(
                modifier = Modifier
                    .padding(top = 32.dp)
                    .height(48.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(couleurs.barre)
                    .clickable(onClick = onModifier)
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icone(R.drawable.ic_edit, null, taille = 20.dp)
                Text(
                    text = stringResource(R.string.modifier),
                    style = Typo.item.copy(fontSize = 16.sp, fontWeight = FontWeight.SemiBold),
                    color = couleurs.texte,
                    modifier = Modifier.padding(start = 10.dp),
                )
            }
            if (montrerRecents && recents.isNotEmpty()) {
                RecentsLigne(
                    recents,
                    onChoix = { action, cible -> envoyer(action, texte, cible) },
                    modifier = Modifier.padding(top = 32.dp),
                )
            }
        }
        Bandeau(message, onFin = { message = null })
        BarreEnvoi(texte = texte, envoyer = envoyer)
    }
}
