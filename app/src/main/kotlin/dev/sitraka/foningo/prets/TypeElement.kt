package dev.sitraka.foningo.prets

enum class TypeElement { Lien, Note, Idee }

private val lien = Regex("""https?://\S+|www\.\S+""", RegexOption.IGNORE_CASE)

// Icon of an item, chosen from its content, never by hand
fun typeDe(texte: String): TypeElement = when {
    lien.containsMatchIn(texte) -> TypeElement.Lien
    texte.trim().contains('\n') || texte.trim().length > 80 -> TypeElement.Note
    else -> TypeElement.Idee
}

// First non-blank line, shown as the title of an item
fun titreDe(texte: String): String =
    texte.lineSequence().map { it.trim() }.firstOrNull { it.isNotEmpty() }.orEmpty()
