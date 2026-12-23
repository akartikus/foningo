package dev.sitraka.foningo.actions

import android.app.DatePickerDialog
import android.content.ActivityNotFoundException
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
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
import dev.sitraka.foningo.ui.EntreeBarre
import dev.sitraka.foningo.ui.FeuilleChoix
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.ZoneOffset

fun copier(contexte: Context, texte: String) {
    val presse = contexte.getSystemService(ClipboardManager::class.java)
    presse.setPrimaryClip(ClipData.newPlainText("foningo", texte))
    // Android 13+ shows its own confirmation
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
        Toast.makeText(contexte, R.string.copie, Toast.LENGTH_SHORT).show()
    }
}

// Runs the actions of the bar. Returns a function (action, text) -> Unit.
// Some actions first ask something: a date, a file, a transformation.
// onFait is called only when the other app was opened or the file written:
// Foningo never knows if the message was really sent.
@Composable
fun rememberEnvoi(
    onFait: (Action) -> Unit,
    onMessage: (Int) -> Unit,
    onTransforme: (String) -> Unit,
): (Action, String) -> Unit {
    val contexte = LocalContext.current
    val reglages = (contexte.applicationContext as FoningoApp).reglages
    val scope = rememberCoroutineScope()
    val fait by rememberUpdatedState(onFait)
    val message by rememberUpdatedState(onMessage)
    val transforme by rememberUpdatedState(onTransforme)

    // Text waiting for a picker (date, file) to answer
    var enAttente by remember { mutableStateOf("") }
    var choixDate by remember { mutableStateOf(false) }
    var choixTransf by remember { mutableStateOf(false) }

    fun ouvrir(intent: Intent, action: Action, echec: Int = R.string.echec_aucune_app) {
        try {
            contexte.startActivity(intent)
            fait(action)
        } catch (_: ActivityNotFoundException) {
            message(echec)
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
                fait(action)
            } else {
                // The remembered file may be gone: ask again next time
                if (ajouter) reglages.changerFichierMarkdown(null)
                message(R.string.echec_fichier)
            }
        }
    }

    val creerFichier = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("text/markdown")) { uri ->
        if (uri != null) ecrire(uri, enAttente, Action.MarkdownNouveau, ajouter = false)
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

    if (choixDate) {
        val texte = enAttente
        DisposableEffect(Unit) {
            val aujourdhui = LocalDate.now()
            val dialogue = DatePickerDialog(
                contexte,
                { _, annee, mois, jour ->
                    val debut = LocalDate.of(annee, mois + 1, jour).atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
                    ouvrir(intentCalendrier(texte, debut), Action.Calendrier)
                },
                aujourdhui.year, aujourdhui.monthValue - 1, aujourdhui.dayOfMonth,
            )
            dialogue.setOnDismissListener { choixDate = false }
            dialogue.show()
            onDispose { dialogue.setOnDismissListener(null); dialogue.dismiss() }
        }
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

    return { action, texte ->
        if (texte.isNotBlank()) {
            enAttente = texte
            when (action) {
                Action.Sms -> ouvrir(intentSms(texte), action)
                Action.Email -> ouvrir(intentEmail(texte), action)
                Action.Calendrier -> choixDate = true
                Action.Tache -> {
                    val pm = contexte.packageManager
                    val installees = APPS_TACHES.filter { pm.getLaunchIntentForPackage(it) != null }
                    when (installees.size) {
                        0 -> message(R.string.echec_taches)
                        1 -> ouvrir(intentTexte(texte, installees[0]), action)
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
                Action.WhatsApp -> ouvrir(intentWhatsApp(texte), action, R.string.echec_whatsapp)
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
                    val memorise = reglages.fichierMarkdown.value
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

// File name from the first line, safe for any file system
fun nomFichier(texte: String): String {
    val base = premiereLigne(texte).replace(Regex("[^\\p{L}\\p{N} _-]"), "").trim().take(40).trim()
    return (base.ifEmpty { "note" }) + ".md"
}
