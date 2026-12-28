package dev.sitraka.foningo.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalAccessibilityManager
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import dev.sitraka.foningo.R
import dev.sitraka.foningo.theme.ThemeFoningo
import dev.sitraka.foningo.theme.Typo
import kotlinx.coroutines.delay

// Short message, with "Annuler" when the change can be undone
class Message(@StringRes val texte: Int, val annuler: (() -> Unit)? = null)

private const val DUREE_MS = 3_000L

@Composable
fun Bandeau(message: Message?, onFin: () -> Unit, modifier: Modifier = Modifier) {
    if (message == null) return
    val couleurs = ThemeFoningo.couleurs
    val cycle = LocalLifecycleOwner.current.lifecycle

    // Longer only if the phone's accessibility settings ask for it
    val duree = LocalAccessibilityManager.current?.calculateRecommendedTimeoutMillis(
        originalTimeoutMillis = DUREE_MS,
        containsText = true,
        containsControls = message.annuler != null,
    ) ?: DUREE_MS

    // The timer only runs while the app is on screen: after leaving for
    // another app, the message is still there when the user comes back
    LaunchedEffect(message) {
        cycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            delay(duree)
            onFin()
        }
    }

    Row(
        modifier = modifier
            .padding(horizontal = 24.dp, vertical = 12.dp)
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(couleurs.texte)
            .padding(start = 18.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = stringResource(message.texte),
            style = Typo.secondaire,
            color = couleurs.fond,
            modifier = Modifier.weight(1f),
        )
        message.annuler?.let { annuler ->
            Box(
                modifier = Modifier
                    .clickable {
                        annuler()
                        onFin()
                    }
                    .heightIn(min = 48.dp)
                    .padding(horizontal = 18.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = stringResource(R.string.annuler),
                    style = Typo.secondaire.copy(fontWeight = FontWeight.SemiBold),
                    color = couleurs.fond,
                )
            }
        }
    }
}
