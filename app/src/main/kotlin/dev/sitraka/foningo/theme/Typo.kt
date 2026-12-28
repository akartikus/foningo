package dev.sitraka.foningo.theme

import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import dev.sitraka.foningo.R

// One variable font file, two weights
@OptIn(ExperimentalTextApi::class)
val SourceSans3 = FontFamily(
    Font(
        R.font.source_sans_3,
        weight = FontWeight.Normal,
        variationSettings = FontVariation.Settings(FontVariation.weight(400)),
    ),
    Font(
        R.font.source_sans_3,
        weight = FontWeight.SemiBold,
        variationSettings = FontVariation.Settings(FontVariation.weight(600)),
    ),
)

// Sizes come from docs/reference.md, section 3
object Typo {
    val titreEcran = TextStyle(fontFamily = SourceSans3, fontWeight = FontWeight.SemiBold, fontSize = 32.sp)
    val texteSaisi = TextStyle(fontFamily = SourceSans3, fontSize = 28.sp)
    val item = TextStyle(fontFamily = SourceSans3, fontSize = 17.sp)
    val secondaire = TextStyle(fontFamily = SourceSans3, fontSize = 14.sp)
    val labelAction = TextStyle(fontFamily = SourceSans3, fontSize = 12.sp)
}
