package dev.sitraka.foningo.partage

// Shared text plus the title given by the other app, if any.
// The title becomes the first line, so it shows in Prets.
fun assembler(texte: String?, sujet: String?): String? {
    val corps = texte?.trim().orEmpty()
    val titre = sujet?.trim().orEmpty()
    return when {
        corps.isEmpty() && titre.isEmpty() -> null
        corps.isEmpty() -> titre
        titre.isEmpty() || corps.contains(titre) -> corps
        else -> "$titre\n$corps"
    }
}
