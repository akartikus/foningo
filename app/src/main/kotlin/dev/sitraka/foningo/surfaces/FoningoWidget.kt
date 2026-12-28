package dev.sitraka.foningo.surfaces

import android.content.Context
import android.content.Intent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.ColorFilter
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.size
import androidx.glance.layout.width
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import dev.sitraka.foningo.ACTION_NOUVEAU
import dev.sitraka.foningo.ACTION_PRETS
import dev.sitraka.foningo.FoningoApp
import dev.sitraka.foningo.MainActivity
import dev.sitraka.foningo.R
import dev.sitraka.foningo.donnees.Element
import dev.sitraka.foningo.prets.titreDe
import dev.sitraka.foningo.theme.Couleurs
import dev.sitraka.foningo.theme.couleursDe
import kotlinx.coroutines.flow.first

private const val NB_ELEMENTS = 3

// Top: "Nouveau" (one tap, blank page). Below: the latest items of Prets.
class FoningoWidget : GlanceAppWidget() {

    override suspend fun provideGlance(contexte: Context, id: GlanceId) {
        val base = (contexte.applicationContext as FoningoApp).base
        val elements = base.elementDao().observerPrets().first()
        // Colors of the theme chosen in the app (the font stays the system one)
        val couleurs = couleursDe((contexte.applicationContext as FoningoApp).reglages.theme.value)
        provideContent { Contenu(contexte, elements, couleurs) }
    }
}

class FoningoWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget = FoningoWidget()
}

@androidx.compose.runtime.Composable
private fun Contenu(contexte: Context, elements: List<Element>, couleurs: Couleurs) {
    fun ouvrir(action: String) = actionStartActivity(
        Intent(contexte, MainActivity::class.java).setAction(action),
    )
    val texte = ColorProvider(couleurs.texte)
    val discret = ColorProvider(couleurs.texteSecondaire)

    Column(
        modifier = GlanceModifier.fillMaxSize().background(couleurs.fond).cornerRadius(24.dp).padding(12.dp),
    ) {
        // Nouveau
        Row(
            modifier = GlanceModifier
                .fillMaxWidth()
                .height(48.dp)
                .background(couleurs.barre)
                .cornerRadius(24.dp)
                .padding(horizontal = 16.dp)
                .clickable(ouvrir(ACTION_NOUVEAU)),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Image(
                provider = ImageProvider(R.drawable.ic_edit),
                contentDescription = null,
                modifier = GlanceModifier.size(22.dp),
                colorFilter = ColorFilter.tint(ColorProvider(couleurs.icones)),
            )
            Spacer(GlanceModifier.width(12.dp))
            Text(
                text = contexte.getString(R.string.nouvel_element),
                style = TextStyle(color = texte, fontSize = 17.sp, fontWeight = FontWeight.Medium),
            )
        }
        Spacer(GlanceModifier.height(8.dp))
        // Prets
        Column(modifier = GlanceModifier.fillMaxWidth().clickable(ouvrir(ACTION_PRETS))) {
            if (elements.isEmpty()) {
                Text(
                    text = contexte.getString(R.string.widget_vide),
                    style = TextStyle(color = discret, fontSize = 14.sp),
                    modifier = GlanceModifier.padding(8.dp),
                )
            } else {
                elements.take(NB_ELEMENTS).forEach {
                    Text(
                        text = titreDe(it.texte),
                        style = TextStyle(color = texte, fontSize = 14.sp),
                        maxLines = 1,
                        modifier = GlanceModifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
                    )
                }
            }
        }
    }
}

private fun GlanceModifier.background(couleur: Color) = background(ColorProvider(couleur))
