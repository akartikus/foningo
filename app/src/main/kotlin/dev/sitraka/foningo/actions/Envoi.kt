package dev.sitraka.foningo.actions

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.widget.Toast
import dev.sitraka.foningo.R

fun copier(contexte: Context, texte: String) {
    val presse = contexte.getSystemService(ClipboardManager::class.java)
    presse.setPrimaryClip(ClipData.newPlainText("foningo", texte))
    // Android 13+ shows its own confirmation
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
        Toast.makeText(contexte, R.string.copie, Toast.LENGTH_SHORT).show()
    }
}

fun partager(contexte: Context, texte: String) {
    val envoi = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, texte)
    }
    contexte.startActivity(Intent.createChooser(envoi, null))
}
