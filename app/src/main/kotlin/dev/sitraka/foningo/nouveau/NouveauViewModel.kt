package dev.sitraka.foningo.nouveau

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import dev.sitraka.foningo.FoningoApp
import dev.sitraka.foningo.donnees.Element
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

private const val CLE_ID = "id"

// idInitial: item to edit, or 0 for a blank page
class NouveauViewModel(
    application: Application,
    private val etat: SavedStateHandle,
    idInitial: Long,
) : AndroidViewModel(application) {

    private val dao = (application as FoningoApp).base.elementDao()

    // After the system kills the app, the saved id brings the draft back
    private var id: Long = etat[CLE_ID] ?: idInitial

    val idCourant: Long get() = id

    private val _texte = MutableStateFlow("")
    val texte: StateFlow<String> = _texte

    private val _sauve = MutableStateFlow(true)
    val sauve: StateFlow<Boolean> = _sauve

    // Set once the saved text is loaded, so the field never flashes empty
    private val _pret = MutableStateFlow(false)
    val pret: StateFlow<Boolean> = _pret

    init {
        viewModelScope.launch {
            dao.supprimerVides()
            if (id != 0L) _texte.value = dao.trouver(id)?.texte.orEmpty()
            _pret.value = true
            ecouterSaisie()
        }
    }

    fun saisir(nouveau: String) {
        // Same text again (field filled from the saved note): nothing to save
        if (nouveau == _texte.value) return
        _texte.value = nouveau
        _sauve.value = false
    }

    // Collected one value at a time: no risk of inserting the same draft twice
    private suspend fun ecouterSaisie() {
        _texte.collect { texte ->
            sauver(texte)
            if (_texte.value == texte) _sauve.value = true
        }
    }

    private suspend fun sauver(texte: String) {
        val maintenant = System.currentTimeMillis()
        if (id == 0L) {
            // A blank draft is never stored
            if (texte.isBlank()) return
            id = dao.inserer(Element(texte = texte, creeLe = maintenant, modifieLe = maintenant))
            etat[CLE_ID] = id
        } else {
            val existant = dao.trouver(id) ?: return
            if (existant.texte != texte) dao.modifier(existant.copy(texte = texte, modifieLe = maintenant))
        }
    }

    // Leaving with an empty page removes the empty row
    fun quitter() {
        viewModelScope.launch { dao.supprimerVides() }
    }
}
