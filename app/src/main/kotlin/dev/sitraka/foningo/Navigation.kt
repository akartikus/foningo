package dev.sitraka.foningo

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

enum class Ecran { Nouveau, Prets, Actions, Parametres, Archive }

// What other parts of Android ask the app to open (shortcuts, tile, widget)
const val ACTION_NOUVEAU = "dev.sitraka.foningo.NOUVEAU"
const val ACTION_PRETS = "dev.sitraka.foningo.PRETS"

// id = item shown or edited, 0 = none (blank page).
// ordre is different for every visit, so a new visit never reuses the screen state of an old one.
data class Etape(val ecran: Ecran, val id: Long = 0, val ordre: Long = 0)

// Back stack of screens. Kept in SavedStateHandle to survive the system killing the app.
// The app opens on Nouveau, and back from Nouveau goes to Prets.
class Navigation(private val etat: SavedStateHandle) : ViewModel() {
    private var pile: List<Etape> = lire()
    private var compteur: Long = etat[CLE_COMPTEUR] ?: pile.maxOf { it.ordre }

    private val _etape = MutableStateFlow(pile.last())
    val etape: StateFlow<Etape> = _etape

    val peutRevenir: Boolean get() = pile.size > 1

    fun aller(ecran: Ecran, id: Long = 0L) {
        compteur++
        etat[CLE_COMPTEUR] = compteur
        changer(pile + Etape(ecran, id, compteur))
    }

    // Back button: false when there is nothing to go back to (leave the app)
    fun retour(): Boolean {
        if (!peutRevenir) return false
        changer(pile.dropLast(1))
        return true
    }

    // From a shortcut, the tile or the widget: a blank page, with Prets behind it
    fun ouvrirNouveau() {
        compteur++
        etat[CLE_COMPTEUR] = compteur
        changer(listOf(Etape(Ecran.Prets), Etape(Ecran.Nouveau, 0, compteur)))
    }

    // After an action the item is gone from Prets: start again from the list
    fun repartirDePrets() {
        changer(listOf(Etape(Ecran.Prets)))
    }

    private fun changer(nouvelle: List<Etape>) {
        pile = nouvelle
        etat[CLE] = pile.joinToString(",") { "${it.ecran.name}:${it.id}:${it.ordre}" }
        _etape.value = pile.last()
    }

    private fun lire(): List<Etape> {
        val texte: String? = etat[CLE]
        val lue = texte?.split(",")?.mapNotNull {
            val p = it.split(":").takeIf { p -> p.size == 3 } ?: return@mapNotNull null
            Etape(
                Ecran.entries.firstOrNull { e -> e.name == p[0] } ?: return@mapNotNull null,
                p[1].toLongOrNull() ?: 0L,
                p[2].toLongOrNull() ?: 0L,
            )
        }
        return if (lue.isNullOrEmpty()) listOf(Etape(Ecran.Prets), Etape(Ecran.Nouveau)) else lue
    }

    private companion object {
        const val CLE = "pile"
        const val CLE_COMPTEUR = "compteur"
    }
}
