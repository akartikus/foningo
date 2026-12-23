package dev.sitraka.foningo.donnees

import android.content.Context
import dev.sitraka.foningo.actions.ListeActions
import dev.sitraka.foningo.theme.NomTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

// Small settings kept in SharedPreferences (no extra library for a few values)
class Reglages(contexte: Context) {
    private val prefs = contexte.getSharedPreferences("reglages", Context.MODE_PRIVATE)

    private val _actions = MutableStateFlow(ListeActions.depuisTexte(prefs.getString("actions", null)))
    val actions: StateFlow<ListeActions> = _actions

    private val _theme = MutableStateFlow(
        NomTheme.entries.firstOrNull { it.name == prefs.getString("theme", null) } ?: NomTheme.BleuPigeon,
    )
    val theme: StateFlow<NomTheme> = _theme

    private val _archiverApresAction = MutableStateFlow(prefs.getBoolean("archiver", true))
    val archiverApresAction: StateFlow<Boolean> = _archiverApresAction

    private val _recents = MutableStateFlow(prefs.getBoolean("recents", true))
    val recents: StateFlow<Boolean> = _recents

    // File chosen for "Markdown ajouter", kept between uses
    private val _fichierMarkdown = MutableStateFlow(prefs.getString("fichier_markdown", null))
    val fichierMarkdown: StateFlow<String?> = _fichierMarkdown

    fun changerActions(liste: ListeActions) {
        _actions.value = liste
        prefs.edit().putString("actions", liste.enTexte()).apply()
    }

    fun changerTheme(nom: NomTheme) {
        _theme.value = nom
        prefs.edit().putString("theme", nom.name).apply()
    }

    fun changerArchiverApresAction(valeur: Boolean) {
        _archiverApresAction.value = valeur
        prefs.edit().putBoolean("archiver", valeur).apply()
    }

    fun changerRecents(valeur: Boolean) {
        _recents.value = valeur
        prefs.edit().putBoolean("recents", valeur).apply()
    }

    fun changerFichierMarkdown(uri: String?) {
        _fichierMarkdown.value = uri
        prefs.edit().putString("fichier_markdown", uri).apply()
    }
}
