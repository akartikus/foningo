package dev.sitraka.foningo.prets

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import dev.sitraka.foningo.FoningoApp
import dev.sitraka.foningo.donnees.Element
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class PretsViewModel(application: Application, private val etat: SavedStateHandle) :
    AndroidViewModel(application) {

    private val dao = (application as FoningoApp).base.elementDao()

    // The search text survives rotation
    val requete: StateFlow<String> = etat.getStateFlow("requete", "")

    // null until the first read, so the screen never flashes "empty"
    val elements: StateFlow<List<Element>?> =
        combine(dao.observerPrets(), requete) { tous, cherche ->
            tous.filter { correspond(it.texte, cherche) }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    // True when no note at all, whatever the search says
    val vide: StateFlow<Boolean?> =
        dao.observerPrets().map { it.isEmpty() }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun rechercher(texte: String) {
        etat["requete"] = texte
    }

    private val archivage = (application as FoningoApp).archivage

    fun archiver(element: Element) = archivage.archiver(element.id)

    fun supprimer(element: Element) = archivage.supprimer(element)
}
