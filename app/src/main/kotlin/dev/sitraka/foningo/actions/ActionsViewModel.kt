package dev.sitraka.foningo.actions

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import dev.sitraka.foningo.FoningoApp
import dev.sitraka.foningo.donnees.Element
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class ActionsViewModel(application: Application, id: Long) : AndroidViewModel(application) {
    private val dao = (application as FoningoApp).base.elementDao()

    val element: StateFlow<Element?> =
        dao.observer(id).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
}
