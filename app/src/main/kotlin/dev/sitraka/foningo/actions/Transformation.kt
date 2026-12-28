package dev.sitraka.foningo.actions

import androidx.annotation.StringRes
import dev.sitraka.foningo.R

enum class Transformation(@StringRes val label: Int) {
    Majuscules(R.string.transf_majuscules),
    Minuscules(R.string.transf_minuscules),
    UneLigne(R.string.transf_une_ligne),
    EspacesEnTrop(R.string.transf_espaces),
    Puces(R.string.transf_puces),
}

fun appliquer(texte: String, transformation: Transformation): String = when (transformation) {
    Transformation.Majuscules -> texte.uppercase()
    Transformation.Minuscules -> texte.lowercase()
    Transformation.UneLigne ->
        texte.lines().map { it.trim() }.filter { it.isNotEmpty() }.joinToString(" ")
    Transformation.EspacesEnTrop ->
        texte.lines().joinToString("\n") { it.trimEnd().replace(Regex("[ \t]+"), " ") }
            .replace(Regex("\n{3,}"), "\n\n").trim()
    Transformation.Puces ->
        texte.lines().filter { it.isNotBlank() }.joinToString("\n") {
            val ligne = it.trim()
            if (ligne.startsWith("- ")) ligne else "- $ligne"
        }
}
