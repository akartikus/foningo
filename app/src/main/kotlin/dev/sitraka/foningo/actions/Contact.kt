package dev.sitraka.foningo.actions

// A recent person is stored as "contact:" + number or address
private const val PREFIXE = "contact:"

// Actions that go to a person chosen in the phone's contacts
val ACTIONS_CONTACT = setOf(Action.Sms, Action.Email, Action.WhatsApp)

fun cleContact(valeur: String) = PREFIXE + valeur

fun valeurContact(cle: String?): String? = cle?.takeIf { it.startsWith(PREFIXE) }?.removePrefix(PREFIXE)

// Shown under the circle: the first name only
fun prenomDe(nom: String): String = nom.trim().substringBefore(' ')

fun initialeDe(nom: String): String = nom.trim().take(1).uppercase()
