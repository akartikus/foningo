package dev.sitraka.foningo.archive

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.sitraka.foningo.FoningoApp
import dev.sitraka.foningo.R
import dev.sitraka.foningo.prets.ElementBalayable
import dev.sitraka.foningo.prets.EtatVide
import dev.sitraka.foningo.prets.Geste
import dev.sitraka.foningo.theme.ThemeFoningo
import dev.sitraka.foningo.theme.Typo
import dev.sitraka.foningo.ui.Bandeau
import dev.sitraka.foningo.ui.Icone

// Archived items. Swipe right = put back in Prets, swipe left = delete. Both can be undone.
@Composable
fun ArchiveEcran(onRetour: () -> Unit, onElement: (Long) -> Unit) {
    val vm: ArchiveViewModel = viewModel()
    val couleurs = ThemeFoningo.couleurs
    val elements by vm.elements.collectAsState()
    val annulations = (LocalContext.current.applicationContext as FoningoApp).annulations
    val message by annulations.message.collectAsState()
    var confirmer by remember { mutableStateOf(false) }

    Box(Modifier.fillMaxSize().background(couleurs.fond).safeDrawingPadding()) {
        Column(Modifier.fillMaxSize()) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(48.dp).clickable(onClick = onRetour), contentAlignment = Alignment.Center) {
                    Icone(R.drawable.ic_chevron_left, stringResource(R.string.retour))
                }
                Box(Modifier.weight(1f))
                if (!elements.isNullOrEmpty()) {
                    TextButton(onClick = { confirmer = true }) {
                        Text(stringResource(R.string.vider), style = Typo.item, color = couleurs.texte)
                    }
                }
            }
            Text(
                stringResource(R.string.archive),
                style = Typo.titreEcran,
                color = couleurs.texte,
                modifier = Modifier.padding(start = 24.dp, bottom = 16.dp),
            )
            val liste = elements
            when {
                liste == null -> Unit
                liste.isEmpty() -> EtatVide(R.drawable.ic_archive, stringResource(R.string.archive_vide))
                else -> LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 24.dp, end = 24.dp, bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(liste, key = { it.id }) { element ->
                        ElementBalayable(
                            element = element,
                            onOuvrir = { onElement(element.id) },
                            debut = Geste(R.drawable.ic_undo, R.string.restaurer) { vm.restaurer(element) },
                            fin = Geste(R.drawable.ic_delete, R.string.supprimer, danger = true) { vm.supprimer(element) },
                        )
                    }
                }
            }
        }
        Bandeau(message, onFin = annulations::effacer, modifier = Modifier.align(Alignment.BottomCenter))
    }

    // Emptying is the one thing that cannot be undone, so it asks first
    if (confirmer) {
        AlertDialog(
            onDismissRequest = { confirmer = false },
            containerColor = couleurs.carte,
            title = { Text(stringResource(R.string.vider_titre), style = Typo.item, color = couleurs.texte) },
            text = { Text(stringResource(R.string.vider_texte), style = Typo.secondaire, color = couleurs.texteSecondaire) },
            confirmButton = {
                TextButton(onClick = { confirmer = false; vm.vider() }) {
                    Text(stringResource(R.string.vider), style = Typo.item, color = couleurs.danger)
                }
            },
            dismissButton = {
                TextButton(onClick = { confirmer = false }) {
                    Text(stringResource(R.string.annuler), style = Typo.item, color = couleurs.texteSecondaire)
                }
            },
        )
    }
}
