package dev.sitraka.foningo.actions

// Order of all actions, and which ones are switched on.
// The first 4 switched on are the favorites shown in the bar.
data class ListeActions(val ordre: List<Action>, val actives: Set<Action>) {

    val visibles: List<Action> get() = ordre.filter { it in actives }
    val favorites: List<Action> get() = visibles.take(NB_FAVORITES)
    val reste: List<Action> get() = visibles.drop(NB_FAVORITES)

    fun basculer(action: Action): ListeActions =
        copy(actives = if (action in actives) actives - action else actives + action)

    fun deplacer(de: Int, vers: Int): ListeActions {
        if (de !in ordre.indices || vers !in ordre.indices || de == vers) return this
        val nouvelle = ordre.toMutableList()
        nouvelle.add(vers, nouvelle.removeAt(de))
        return copy(ordre = nouvelle)
    }

    // "Sms,Email,...|Sms,Email" : order, then switched on
    fun enTexte(): String = ordre.joinToString(",") { it.name } + "|" + actives.joinToString(",") { it.name }

    companion object {
        const val NB_FAVORITES = 4

        // Markdown needs a file, so it is off until the author wants it
        val parDefaut = ListeActions(
            ordre = Action.entries.toList(),
            actives = Action.entries.toSet() - Action.MarkdownNouveau - Action.MarkdownAjouter,
        )

        // Unknown names are ignored, actions added later in the app are appended
        fun depuisTexte(texte: String?): ListeActions {
            val parties = texte?.split("|") ?: return parDefaut
            if (parties.size != 2) return parDefaut
            fun lire(s: String) = s.split(",").mapNotNull { nom -> Action.entries.firstOrNull { it.name == nom } }
            val ordre = lire(parties[0]).distinct()
            val manquantes = Action.entries - ordre.toSet()
            val actives = lire(parties[1]).toSet() + manquantes.filter { it in parDefaut.actives }
            return ListeActions(ordre + manquantes, actives)
        }
    }
}
