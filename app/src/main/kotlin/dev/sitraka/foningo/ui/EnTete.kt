package dev.sitraka.foningo.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.sitraka.foningo.R
import dev.sitraka.foningo.theme.ThemeFoningo
import dev.sitraka.foningo.theme.Typo

// Menu "..." shared by Nouveau, Prets and Actions
@Composable
fun MenuPlus(onArchive: () -> Unit, onParametres: () -> Unit) {
    val couleurs = ThemeFoningo.couleurs
    var ouvert by remember { mutableStateOf(false) }
    Box {
        Box(
            modifier = Modifier.size(48.dp).clickable { ouvert = true },
            contentAlignment = Alignment.Center,
        ) {
            Icone(R.drawable.ic_more_horiz, stringResource(R.string.menu))
        }
        DropdownMenu(
            expanded = ouvert,
            onDismissRequest = { ouvert = false },
            containerColor = couleurs.carte,
        ) {
            DropdownMenuItem(
                text = { Text(stringResource(R.string.archive), style = Typo.item, color = couleurs.texte) },
                onClick = {
                    ouvert = false
                    onArchive()
                },
            )
            DropdownMenuItem(
                text = { Text(stringResource(R.string.parametres), style = Typo.item, color = couleurs.texte) },
                onClick = {
                    ouvert = false
                    onParametres()
                },
            )
        }
    }
}

// Back arrow, centered app name, menu. The editor adds the pigeon.
@Composable
fun EnTete(
    onRetour: () -> Unit,
    onArchive: () -> Unit,
    onParametres: () -> Unit,
    avecPigeon: Boolean = false,
) {
    val couleurs = ThemeFoningo.couleurs
    Row(
        modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp).padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier.size(48.dp).clickable(onClick = onRetour),
            contentAlignment = Alignment.Center,
        ) {
            Icone(R.drawable.ic_chevron_left, stringResource(R.string.retour))
        }
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // Decoration only, the name next to it says it all
            if (avecPigeon) Icone(R.drawable.ic_pigeon_petit, null, Modifier.padding(end = 6.dp), taille = 28.dp)
            Text(
                text = titre(stringResource(R.string.app_name)),
                style = Typo.item.copy(fontSize = 22.sp, fontWeight = FontWeight.SemiBold),
                color = couleurs.icones,
            )
        }
        MenuPlus(onArchive, onParametres)
    }
}

// The final "go" is yellow in every theme
private val JauneTitre = Color(0xFFF5B83D)

private fun titre(nom: String) = buildAnnotatedString {
    append(nom)
    addStyle(SpanStyle(color = JauneTitre), nom.length - 2, nom.length)
}
