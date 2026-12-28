package dev.sitraka.foningo.ui

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

// The message with "Annuler" shown on Prets and Archive. One for the whole app,
// so it is still there after leaving for another app or turning the phone.
class Annulations {
    private val _message = MutableStateFlow<Message?>(null)
    val message: StateFlow<Message?> = _message

    fun poster(message: Message) {
        _message.value = message
    }

    fun effacer() {
        _message.value = null
    }
}
