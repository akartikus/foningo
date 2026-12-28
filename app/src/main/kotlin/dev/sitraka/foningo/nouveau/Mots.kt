package dev.sitraka.foningo.nouveau

fun compterMots(texte: String): Int =
    texte.split(Regex("\\s+")).count { it.isNotEmpty() }
