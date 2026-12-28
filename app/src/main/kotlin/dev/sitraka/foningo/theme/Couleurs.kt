package dev.sitraka.foningo.theme

import androidx.compose.ui.graphics.Color

enum class NomTheme { BleuPigeon, GrisFonce, Sombre }

class Couleurs(
    val fond: Color,
    val carte: Color,
    val barre: Color,
    val bordure: Color,
    val texte: Color,
    val texteSecondaire: Color,
    val icones: Color,
    val danger: Color,
)

// Values come from docs/reference.md, section 3
private val bleuPigeon = Couleurs(
    fond = Color(0xFFFFFFFF),
    carte = Color(0xFFF2F6FA),
    barre = Color(0xFFEDF2F8),
    bordure = Color(0xFFDCE6EF),
    texte = Color(0xFF33475B),
    texteSecondaire = Color(0xFF5C6F83),
    icones = Color(0xFF2F6FB7),
    danger = Color(0xFFC62828),
)

private val grisFonce = Couleurs(
    fond = Color(0xFFFFFFFF),
    carte = Color(0xFFF4F4F5),
    barre = Color(0xFFECECEE),
    bordure = Color(0xFFE3E3E6),
    texte = Color(0xFF1C1E21),
    texteSecondaire = Color(0xFF6B7280),
    icones = Color(0xFF3F454D),
    danger = Color(0xFFC62828),
)

private val sombre = Couleurs(
    fond = Color(0xFF121417),
    carte = Color(0xFF1C2026),
    barre = Color(0xFF1A1E24),
    bordure = Color(0xFF2A3038),
    texte = Color(0xFFEEF1F5),
    texteSecondaire = Color(0xFF9AA6B5),
    icones = Color(0xFFA9BCCD),
    danger = Color(0xFFFF8A80),
)

fun couleursDe(nom: NomTheme): Couleurs = when (nom) {
    NomTheme.BleuPigeon -> bleuPigeon
    NomTheme.GrisFonce -> grisFonce
    NomTheme.Sombre -> sombre
}
