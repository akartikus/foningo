package dev.sitraka.foningo.archive

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import dev.sitraka.foningo.FoningoApp
import dev.sitraka.foningo.donnees.Element
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class ArchiveViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application as FoningoApp
    private val archivage = app.archivage

    // null until the first read, so the screen never flashes "empty"
    val elements: StateFlow<List<Element>?> = app.base.elementDao().observerArchive()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)

    fun restaurer(element: Element) = archivage.restaurer(element.id)
    fun supprimer(element: Element) = archivage.supprimer(element)
    fun vider() = archivage.viderArchive()
}
