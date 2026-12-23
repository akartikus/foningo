package dev.sitraka.foningo

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

enum class Ecran { Nouveau, Prets, Actions, Parametres }

// Which screen is shown. Kept in SavedStateHandle to survive the system killing the app
class Navigation(private val etat: SavedStateHandle) : ViewModel() {
    private val _ecran = MutableStateFlow(Ecran.valueOf(etat["ecran"] ?: Ecran.Nouveau.name))
    val ecran: StateFlow<Ecran> = _ecran

    // Item shown or edited, 0 = none (blank page)
    var idElement: Long = etat["id"] ?: 0L
        private set

    private var precedent: Ecran = Ecran.valueOf(etat["precedent"] ?: Ecran.Prets.name)

    fun aller(ecran: Ecran, idElement: Long = 0L) {
        if (ecran == Ecran.Parametres) precedent = _ecran.value
        this.idElement = idElement
        _ecran.value = ecran
        etat["ecran"] = ecran.name
        etat["id"] = idElement
        etat["precedent"] = precedent.name
    }

    // Back button: false when there is nothing to go back to (leave the app)
    fun retour(): Boolean {
        when (_ecran.value) {
            Ecran.Nouveau, Ecran.Actions -> aller(Ecran.Prets)
            Ecran.Parametres -> aller(precedent)
            Ecran.Prets -> return false
        }
        return true
    }
}
