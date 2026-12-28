package dev.sitraka.foningo.prets

import java.text.Normalizer

private val accents = Regex("\\p{M}+")

// "Élève" and "eleve" must match
fun normaliser(texte: String): String =
    Normalizer.normalize(texte, Normalizer.Form.NFD).replace(accents, "").lowercase()

fun correspond(texte: String, requete: String): Boolean {
    val cherche = normaliser(requete).trim()
    return cherche.isEmpty() || normaliser(texte).contains(cherche)
}
