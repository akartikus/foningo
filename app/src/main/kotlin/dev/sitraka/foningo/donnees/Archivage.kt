package dev.sitraka.foningo.donnees

import dev.sitraka.foningo.R
import dev.sitraka.foningo.ui.Annulations
import dev.sitraka.foningo.ui.Message
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

// Archive, restore and delete. Each one can be undone from the message shown after it.
// Runs in the app scope: the screen that asked may be gone already (we left for another app).
class Archivage(
    private val dao: ElementDao,
    private val annulations: Annulations,
    private val portee: CoroutineScope,
) {
    fun archiver(id: Long) {
        portee.launch {
            dao.archiver(id, System.currentTimeMillis())
            annulations.poster(Message(R.string.archive_message) { portee.launch { dao.restaurer(id) } })
        }
    }

    fun restaurer(id: Long) {
        portee.launch {
            dao.restaurer(id)
            annulations.poster(
                Message(R.string.restaure_message) { portee.launch { dao.archiver(id, System.currentTimeMillis()) } },
            )
        }
    }

    // Undo puts the same item back with the same id, archived or not as before
    fun supprimer(element: Element) {
        portee.launch {
            dao.supprimer(element.id)
            annulations.poster(Message(R.string.supprime_message) { portee.launch { dao.reinserer(element) } })
        }
    }

    fun viderArchive() {
        portee.launch { dao.viderArchive() }
    }
}
