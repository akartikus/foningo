package dev.sitraka.foningo.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import dev.sitraka.foningo.theme.ThemeFoningo
import dev.sitraka.foningo.theme.Typo

// Bottom sheet with one row per choice. icone = 0 means no icon.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeuilleChoix(entrees: List<EntreeBarre>, onFermer: () -> Unit) {
    val couleurs = ThemeFoningo.couleurs
    ModalBottomSheet(onDismissRequest = onFermer, containerColor = couleurs.carte) {
        Column(Modifier.navigationBarsPadding().padding(bottom = 12.dp)) {
            entrees.forEach { entree ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .clickable {
                            onFermer()
                            entree.onClick()
                        }
                        .padding(horizontal = 24.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (entree.icone != 0) {
                        Icone(entree.icone, null)
                        Spacer(Modifier.width(16.dp))
                    }
                    Text(stringResource(entree.label), style = Typo.item, color = couleurs.texte)
                }
            }
        }
    }
}
