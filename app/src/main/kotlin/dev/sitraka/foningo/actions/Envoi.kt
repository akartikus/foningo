package dev.sitraka.foningo.actions

import android.app.DatePickerDialog
import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.ContactsContract
import android.provider.OpenableColumns
import android.telephony.PhoneNumberUtils
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import dev.sitraka.foningo.FoningoApp
import dev.sitraka.foningo.R
import dev.sitraka.foningo.donnees.Destination
import dev.sitraka.foningo.theme.NomTheme
import dev.sitraka.foningo.ui.EntreeBarre
import dev.sitraka.foningo.ui.FeuilleChoix
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.ZoneOffset
import java.util.Locale

fun copier(contexte: Context, texte: String) {
    val presse = contexte.getSystemService(ClipboardManager::class.java)
    presse.setPrimaryClip(ClipData.newPlainText("foningo", texte))
    // Android 13+ shows its own confirmation
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
        Toast.makeText(contexte, R.string.copie, Toast.LENGTH_SHORT).show()
    }
}

// Runs the actions of the bar. Returns a function (action, text, target) -> Unit.
// target = app package or file address when the user taps a recent place, else null.
// Some actions first ask something: a date, a file, a transformation.
// onFait is called only when the other app was opened or the file written:
// Foningo never knows if the message was really sent.
@Composable
fun rememberEnvoi(
    onFait: (Action) -> Unit,
    onMessage: (Int) -> Unit,
    onTransforme: (String) -> Unit,
): (Action, String, String?) -> Unit {
    val contexte = LocalContext.current
    val app = contexte.applicationContext as FoningoApp
    val reglages = app.reglages
    val scope = rememberCoroutineScope()
    val fait by rememberUpdatedState(onFait)
    val message by rememberUpdatedState(onMessage)
    val transforme by rememberUpdatedState(onTransforme)

    // Text waiting for a picker (date, file) to answer
    var enAttente by remember { mutableStateOf("") }
    var cibleEnAttente by remember { mutableStateOf<String?>(null) }
    var choixDate by remember { mutableStateOf(false) }
    var choixTransf by remember { mutableStateOf(false) }
    var actionContact by remember { mutableStateOf<Action?>(null) }
    // Asking "a contact or someone else" before SMS, e-mail and WhatsApp
    var choixPersonne by remember { mutableStateOf<Action?>(null) }

    // Remember where the note went, only when we really know the app
    fun noter(action: Action, cle: String?, nom: String?) {
        if (cle != null && nom != null) {
            scope.launch {
                app.base.destinationDao().noter(
                    Destination(action = action.name, cle = cle, nom = nom, dernierUsage = System.currentTimeMillis()),
                )
                app.base.destinationDao().garderLesDerniers()
            }
        }
    }

    fun nomApp(paquet: String): String? = try {
        val pm = contexte.packageManager
        pm.getApplicationLabel(pm.getApplicationInfo(paquet, 0)).toString()
    } catch (_: Exception) {
        null
    }

    // contact = (key, name) of the person; name is null when the person comes from a recent
    fun ouvrir(
        intent: Intent,
        action: Action,
        echec: Int = R.string.echec_aucune_app,
        contact: Pair<String, String?>? = null,
    ) {
        // The default app for this intent, if there is a single one (not the "choose an app" list)
        val paquet = intent.`package`
            ?: intent.resolveActivity(contexte.packageManager)?.packageName?.takeIf { it != "android" && it != contexte.packageName }
        val destination = if (action in APPS_CONNUES) paquet else null
        try {
            contexte.startActivity(intent)
            if (contact == null) {
                noter(action, destination, destination?.let(::nomApp))
            } else if (contact.second != null) {
                noter(action, contact.first, contact.second)
            } else {
                scope.launch {
                    app.base.destinationDao().toucher(action.name, contact.first, System.currentTimeMillis())
                }
            }
            fait(action)
        } catch (_: ActivityNotFoundException) {
            message(echec)
        }
    }

    // Opens the other app already addressed to the person
    fun envoyerAContact(action: Action, texte: String, valeur: String, nom: String?) {
        val contact = cleContact(valeur) to nom
        when (action) {
            Action.Sms -> ouvrir(intentSms(texte, valeur), action, contact = contact)
            Action.Email -> ouvrir(intentEmail(texte, valeur), action, contact = contact)
            Action.WhatsApp ->
                ouvrir(intentWhatsApp(texte, numeroWhatsApp(valeur)), action, R.string.echec_whatsapp, contact)
            else -> {}
        }
    }

    fun ecrire(uri: Uri, texte: String, action: Action, ajouter: Boolean) {
        scope.launch {
            val ok = withContext(Dispatchers.IO) {
                try {
                    contexte.contentResolver.openOutputStream(uri, if (ajouter) "wa" else "wt")?.use {
                        it.write((if (ajouter) "\n\n$texte\n" else texte).toByteArray())
                    } != null
                } catch (_: Exception) {
                    false
                }
            }
            if (ok) {
                noter(Action.MarkdownAjouter, uri.toString(), nomDuFichier(contexte, uri))
                fait(action)
            } else {
                // The remembered file may be gone: ask again next time
                if (ajouter) reglages.changerFichierMarkdown(null)
                message(R.string.echec_fichier)
            }
        }
    }

    val creerFichier = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("text/markdown")) { uri ->
        if (uri != null) {
            // Keep access: this file becomes a recent place to add text to
            try {
                contexte.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION,
                )
            } catch (_: SecurityException) {
            }
            ecrire(uri, enAttente, Action.MarkdownNouveau, ajouter = false)
        }
    }
    val choisirFichier = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            // Keep access to this file for the next times
            contexte.contentResolver.takePersistableUriPermission(
                uri,
                Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_WRITE_URI_PERMISSION,
            )
            reglages.changerFichierMarkdown(uri.toString())
            ecrire(uri, enAttente, Action.MarkdownAjouter, ajouter = true)
        }
    }

    // The system contact list gives access to the one contact chosen, without any permission
    val choisirContact = rememberLauncherForActivityResult(ActivityResultContracts.StartActivityForResult()) { resultat ->
        val action = actionContact
        val uri = resultat.data?.data
        actionContact = null
        if (action != null && uri != null) {
            scope.launch {
                val contact = withContext(Dispatchers.IO) { lireContact(contexte, uri, action) }
                if (contact == null) {
                    message(R.string.echec_contact)
                } else {
                    envoyerAContact(action, enAttente, contact.first, contact.second)
                }
            }
        }
    }

    if (choixDate) {
        val texte = enAttente
        val cible = cibleEnAttente
        DisposableEffect(Unit) {
            val aujourdhui = LocalDate.now()
            val dialogue = DatePickerDialog(
                contexte,
                if (reglages.theme.value == NomTheme.Sombre) R.style.DialogueSombre else 0,
                { _, annee, mois, jour ->
                    val debut = LocalDate.of(annee, mois + 1, jour).atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
                    ouvrir(intentCalendrier(texte, debut, cible), Action.Calendrier)
                },
                aujourdhui.year, aujourdhui.monthValue - 1, aujourdhui.dayOfMonth,
            )
            dialogue.setOnDismissListener { choixDate = false }
            dialogue.show()
            onDispose { dialogue.setOnDismissListener(null); dialogue.dismiss() }
        }
    }

    choixPersonne?.let { action ->
        val texte = enAttente
        FeuilleChoix(
            entrees = listOf(
                EntreeBarre(0, R.string.un_contact) {
                    actionContact = action
                    try {
                        choisirContact.launch(Intent(Intent.ACTION_PICK, listeContacts(action)))
                    } catch (_: ActivityNotFoundException) {
                        actionContact = null
                        message(R.string.echec_aucune_app)
                    }
                },
                // The other app asks for the number: nothing is remembered
                EntreeBarre(0, R.string.autre_personne) {
                    when (action) {
                        Action.Sms -> ouvrir(intentSms(texte), action)
                        Action.Email -> ouvrir(intentEmail(texte), action)
                        else -> ouvrir(intentWhatsApp(texte), action, R.string.echec_whatsapp)
                    }
                },
            ),
            onFermer = { choixPersonne = null },
        )
    }

    if (choixTransf) {
        val texte = enAttente
        FeuilleChoix(
            entrees = Transformation.entries.map { t ->
                EntreeBarre(0, t.label) { transforme(appliquer(texte, t)) }
            },
            onFermer = { choixTransf = false },
        )
    }

    return { action, texte, cible ->
        if (texte.isNotBlank()) {
            enAttente = texte
            cibleEnAttente = cible
            when (action) {
                Action.Sms, Action.Email, Action.WhatsApp -> {
                    val valeur = valeurContact(cible)
                    if (valeur != null) {
                        envoyerAContact(action, texte, valeur, null)
                    } else {
                        choixPersonne = action
                    }
                }
                Action.Calendrier -> choixDate = true
                Action.Tache -> {
                    val pm = contexte.packageManager
                    val installees = APPS_TACHES.filter { pm.getLaunchIntentForPackage(it) != null }
                    when {
                        cible != null -> ouvrir(intentTexte(texte, cible), action)
                        installees.isEmpty() -> message(R.string.echec_taches)
                        installees.size == 1 -> ouvrir(intentTexte(texte, installees[0]), action)
                        else -> {
                            // Several task apps: the system list, limited to them
                            val choix = Intent.createChooser(intentTexte(texte, installees[0]), null)
                                .putExtra(
                                    Intent.EXTRA_INITIAL_INTENTS,
                                    installees.drop(1).map { intentTexte(texte, it) }.toTypedArray(),
                                )
                            ouvrir(choix, action)
                        }
                    }
                }
                Action.Partager -> ouvrir(Intent.createChooser(intentTexte(texte), null), action)
                Action.Copier -> {
                    copier(contexte, texte)
                    fait(action)
                }
                Action.OuvrirLien -> {
                    val lien = premierLien(texte)
                    if (lien == null) message(R.string.echec_lien) else ouvrir(intentLien(lien), action)
                }
                Action.Transformations -> choixTransf = true
                Action.MarkdownNouveau -> creerFichier.launch(nomFichier(texte))
                Action.MarkdownAjouter -> {
                    // A recent file, else the file chosen before, else ask once
                    val memorise = cible ?: reglages.fichierMarkdown.value
                    if (memorise == null) {
                        choisirFichier.launch(arrayOf("text/markdown", "text/plain", "text/*"))
                    } else {
                        ecrire(Uri.parse(memorise), texte, action, ajouter = true)
                    }
                }
            }
        }
    }
}

// Actions that open one other app, whose name is worth remembering
private val APPS_CONNUES = setOf(Action.Calendrier, Action.Tache)

private fun listeContacts(action: Action): Uri =
    if (action == Action.Email) ContactsContract.CommonDataKinds.Email.CONTENT_URI
    else ContactsContract.CommonDataKinds.Phone.CONTENT_URI

// Name and number (or address) of the contact the user picked
private fun lireContact(contexte: Context, uri: Uri, action: Action): Pair<String, String?>? {
    val colonne = if (action == Action.Email) {
        ContactsContract.CommonDataKinds.Email.ADDRESS
    } else {
        ContactsContract.CommonDataKinds.Phone.NUMBER
    }
    val projection = arrayOf(colonne, ContactsContract.Contacts.DISPLAY_NAME)
    return contexte.contentResolver.query(uri, projection, null, null, null)?.use {
        if (!it.moveToFirst()) return@use null
        val valeur = it.getString(0)?.trim().orEmpty()
        if (valeur.isEmpty()) null else valeur to it.getString(1)
    }
}

// WhatsApp wants digits with the country code. Null if the number cannot be read that way.
private fun numeroWhatsApp(numero: String): String? =
    PhoneNumberUtils.formatNumberToE164(numero, Locale.getDefault().country)?.removePrefix("+")

private fun nomDuFichier(contexte: Context, uri: Uri): String? =
    contexte.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use {
        if (it.moveToFirst()) it.getString(0) else null
    }

// File name from the first line, safe for any file system
fun nomFichier(texte: String): String {
    val base = premiereLigne(texte).replace(Regex("[^\\p{L}\\p{N} _-]"), "").trim().take(40).trim()
    return (base.ifEmpty { "note" }) + ".md"
}
