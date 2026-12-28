package dev.sitraka.foningo.parametres

import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.room.withTransaction
import dev.sitraka.foningo.FoningoApp
import dev.sitraka.foningo.R
import dev.sitraka.foningo.donnees.Element
import dev.sitraka.foningo.donnees.ImportInvalide
import dev.sitraka.foningo.donnees.enJson
import dev.sitraka.foningo.donnees.enMarkdown
import dev.sitraka.foningo.donnees.enTexte
import dev.sitraka.foningo.donnees.lireJson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.IOException
import java.time.LocalDate

enum class Format(val mime: String, val extension: String) {
    Markdown("text/markdown", "md"),
    Texte("text/plain", "txt"),
    Json("application/json", "json"),
}

// Two pickers of the system: one to choose where the file goes, one to choose the file to read.
// Returns (start export of a format, start import).
@Composable
fun rememberEchange(): Pair<(Format) -> Unit, () -> Unit> {
    val contexte = LocalContext.current
    val app = contexte.applicationContext as FoningoApp
    val scope = rememberCoroutineScope()
    // Kept across recompositions: the picker answers later
    var formatEnAttente by remember { mutableStateOf(Format.Markdown) }

    val creer = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("*/*")) { uri ->
        if (uri != null) scope.launch { exporter(contexte, app, uri, formatEnAttente) }
    }
    val ouvrir = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) scope.launch { importer(contexte, app, uri) }
    }

    val exporter = { format: Format ->
        formatEnAttente = format
        creer.launch("foningo-${LocalDate.now()}.${format.extension}")
    }
    val importer = { ouvrir.launch(arrayOf("application/json", "text/plain", "application/octet-stream")) }
    return exporter to importer
}

private fun message(contexte: Context, texte: String) =
    Toast.makeText(contexte, texte, Toast.LENGTH_LONG).show()

// Markdown and text: Prets only. JSON: everything, so it can come back as it was.
private suspend fun exporter(contexte: Context, app: FoningoApp, uri: Uri, format: Format) {
    val dao = app.base.elementDao()
    val elements = if (format == Format.Json) dao.listerTous() else dao.listerPrets()
    if (elements.isEmpty()) {
        message(contexte, contexte.getString(R.string.export_rien))
        return
    }
    val contenu = when (format) {
        Format.Markdown -> enMarkdown(elements)
        Format.Texte -> enTexte(elements)
        Format.Json -> enJson(elements)
    }
    val ok = withContext(Dispatchers.IO) {
        try {
            contexte.contentResolver.openOutputStream(uri, "wt")?.use { it.write(contenu.toByteArray()) } != null
        } catch (e: IOException) {
            false
        }
    }
    message(contexte, contexte.getString(if (ok) R.string.export_fait else R.string.export_echec))
}

// The file is read and checked first. Then all notes go in one transaction:
// either all of them are added or none.
private suspend fun importer(contexte: Context, app: FoningoApp, uri: Uri) {
    val nouveaux: List<Element> = try {
        val texte = withContext(Dispatchers.IO) {
            contexte.contentResolver.openInputStream(uri)?.use { it.readBytes().decodeToString() }
        } ?: throw ImportInvalide("cannot open")
        lireJson(texte)
    } catch (e: ImportInvalide) {
        message(contexte, contexte.getString(R.string.import_invalide))
        return
    } catch (e: IOException) {
        message(contexte, contexte.getString(R.string.import_invalide))
        return
    }
    val dao = app.base.elementDao()
    var ajoutes = 0
    app.base.withTransaction {
        nouveaux.forEach {
            if (dao.compterIdentiques(it.texte, it.creeLe) == 0) {
                dao.inserer(it.copy(id = 0))
                ajoutes++
            }
        }
    }
    message(contexte, contexte.getString(R.string.import_fait, ajoutes, nouveaux.size - ajoutes))
}
