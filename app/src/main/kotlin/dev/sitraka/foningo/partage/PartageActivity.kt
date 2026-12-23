package dev.sitraka.foningo.partage

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import dev.sitraka.foningo.FoningoApp
import dev.sitraka.foningo.R
import dev.sitraka.foningo.donnees.Element
import kotlinx.coroutines.launch

// No screen: save the shared or selected text, say it in a short message, close
class PartageActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val texte = when (intent.action) {
            Intent.ACTION_SEND -> assembler(
                intent.getStringExtra(Intent.EXTRA_TEXT),
                intent.getStringExtra(Intent.EXTRA_SUBJECT) ?: intent.getStringExtra(Intent.EXTRA_TITLE),
            )
            // Selected text in another app (menu "Nouveau dans Foningo")
            Intent.ACTION_PROCESS_TEXT -> assembler(intent.getCharSequenceExtra(Intent.EXTRA_PROCESS_TEXT)?.toString(), null)
            else -> null
        }
        if (texte == null) {
            finish()
            return
        }

        val dao = (application as FoningoApp).base.elementDao()
        lifecycleScope.launch {
            val message = if (dao.idIdentique(texte) != null) {
                R.string.partage_existe
            } else {
                val maintenant = System.currentTimeMillis()
                dao.inserer(Element(texte = texte, creeLe = maintenant, modifieLe = maintenant))
                R.string.partage_ajoute
            }
            Toast.makeText(applicationContext, message, Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
