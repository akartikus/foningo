package dev.sitraka.foningo.actions

import java.net.URLEncoder

fun premiereLigne(texte: String): String =
    texte.lineSequence().map { it.trim() }.firstOrNull { it.isNotEmpty() }.orEmpty()

class Courrier(val objet: String, val corps: String)

private const val OBJET_MAX = 80

// First line is the subject. A very long first line is cut, and the whole text goes in the body.
fun courrier(texte: String): Courrier {
    val propre = texte.trim()
    val ligne = premiereLigne(propre)
    if (ligne.length > OBJET_MAX) {
        return Courrier(ligne.take(OBJET_MAX).trimEnd() + "…", propre)
    }
    val corps = propre.substringAfter(ligne, "").trim()
    return Courrier(ligne, corps)
}

// Some mail apps ignore the extras and only read the address
fun adresseMailto(adresse: String, c: Courrier): String {
    val corps = c.corps.replace("\r\n", "\n").replace("\n", "\r\n")
    return "mailto:${encoder(adresse).replace("%40", "@")}?subject=${encoder(c.objet)}&body=${encoder(corps)}"
}

// URLEncoder writes a space as "+", mail apps expect "%20"
private fun encoder(texte: String) = URLEncoder.encode(texte, "UTF-8").replace("+", "%20")

private val lien = Regex("""https?://[^\s<>"]+|www\.[^\s<>"]+""", RegexOption.IGNORE_CASE)

// With several links, the first one is opened
fun premierLien(texte: String): String? {
    val trouve = lien.find(texte)?.value?.trimEnd('.', ',', ';', ')', '!', '?') ?: return null
    return if (trouve.startsWith("www.", ignoreCase = true)) "https://$trouve" else trouve
}
