package dev.sitraka.foningo

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

enum class Ecran { Nouveau, Prets, Actions, Parametres, Archive }

// id = item shown or edited, 0 = none (blank page)
data class Etape(val ecran: Ecran, val id: Long = 0)

// Back stack of screens. Kept in SavedStateHandle to survive the system killing the app.
// The app opens on Nouveau, and back from Nouveau goes to Prets.
class Navigation(private val etat: SavedStateHandle) : ViewModel() {
    private var pile: List<Etape> = lire()

    private val _etape = MutableStateFlow(pile.last())
    val etape: StateFlow<Etape> = _etape

    val peutRevenir: Boolean get() = pile.size > 1

    fun aller(ecran: Ecran, id: Long = 0L) {
        changer(pile + Etape(ecran, id))
    }

    // Back button: false when there is nothing to go back to (leave the app)
    fun retour(): Boolean {
        if (!peutRevenir) return false
        changer(pile.dropLast(1))
        return true
    }

    // After an action the item is gone from Prets: start again from the list
    fun repartirDePrets() {
        changer(listOf(Etape(Ecran.Prets)))
    }

    private fun changer(nouvelle: List<Etape>) {
        pile = nouvelle
        etat[CLE] = pile.joinToString(",") { "${it.ecran.name}:${it.id}" }
        _etape.value = pile.last()
    }

    private fun lire(): List<Etape> {
        val texte: String? = etat[CLE]
        val lue = texte?.split(",")?.mapNotNull {
            val (nom, id) = it.split(":").takeIf { p -> p.size == 2 } ?: return@mapNotNull null
            Etape(Ecran.entries.firstOrNull { e -> e.name == nom } ?: return@mapNotNull null, id.toLongOrNull() ?: 0L)
        }
        return if (lue.isNullOrEmpty()) listOf(Etape(Ecran.Prets), Etape(Ecran.Nouveau)) else lue
    }

    private companion object {
        const val CLE = "pile"
    }
}
