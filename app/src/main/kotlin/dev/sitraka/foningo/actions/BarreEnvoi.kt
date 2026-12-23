package dev.sitraka.foningo.actions

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import dev.sitraka.foningo.FoningoApp
import dev.sitraka.foningo.R
import dev.sitraka.foningo.ui.BarreActions
import dev.sitraka.foningo.ui.EntreeBarre
import dev.sitraka.foningo.ui.FeuilleChoix

// Runs an action on the note of the screen. The note leaves Prets once the other app
// is open, if the setting is on: Foningo never knows if the message was really sent.
@Composable
fun rememberEnvoiElement(
    idElement: () -> Long,
    onArchive: () -> Unit,
    onMessage: (Int) -> Unit,
    onTransforme: (String) -> Unit,
): (Action, String, String?) -> Unit {
    val app = LocalContext.current.applicationContext as FoningoApp
    return rememberEnvoi(
        onFait = { action ->
            val id = idElement()
            if (action.archive && app.reglages.archiverApresAction.value && id != 0L) {
                app.archivage.archiver(id)
                onArchive()
            }
        },
        onMessage = onMessage,
        onTransforme = onTransforme,
    )
}

// The action bar of Nouveau and Actions: 4 favorites, then "+" for the rest
@Composable
fun BarreEnvoi(
    texte: String,
    envoyer: (Action, String, String?) -> Unit,
    modifier: Modifier = Modifier,
) {
    val reglages = (LocalContext.current.applicationContext as FoningoApp).reglages
    val liste by reglages.actions.collectAsState()
    var plus by remember { mutableStateOf(false) }

    fun entree(action: Action) = EntreeBarre(action.icone, action.label) { envoyer(action, texte, null) }

    val entrees = liste.favorites.map(::entree) +
        if (liste.reste.isEmpty()) emptyList() else listOf(EntreeBarre(R.drawable.ic_add, R.string.plus) { plus = true })
    BarreActions(entrees, modifier)

    if (plus) {
        FeuilleChoix(liste.reste.map(::entree), onFermer = { plus = false })
    }
}
