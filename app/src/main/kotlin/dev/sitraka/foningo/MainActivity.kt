package dev.sitraka.foningo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.activity.viewModels
import android.content.Intent
import androidx.compose.runtime.getValue
import dev.sitraka.foningo.actions.ActionsEcran
import dev.sitraka.foningo.archive.ArchiveEcran
import dev.sitraka.foningo.nouveau.NouveauEcran
import dev.sitraka.foningo.parametres.ParametresEcran
import dev.sitraka.foningo.prets.PretsEcran
import dev.sitraka.foningo.theme.NomTheme
import dev.sitraka.foningo.theme.ThemeFoningo

class MainActivity : ComponentActivity() {
    private val nav: Navigation by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Only the first launch: after a rotation the saved screen is kept
        if (savedInstanceState == null) ouvrirDepuis(intent)
        setContent {
            // Theme choice comes with ticket 7
            ThemeFoningo(NomTheme.BleuPigeon) {
                val etape by nav.etape.collectAsState()

                // The system back button follows the same rules as the arrows
                BackHandler(enabled = nav.peutRevenir) { nav.retour() }

                when (etape.ecran) {
                    Ecran.Nouveau -> NouveauEcran(
                        idElement = etape.id,
                        visite = etape.ordre,
                        onRetour = { nav.retour() },
                        onApresAction = { nav.repartirDePrets() },
                        onArchive = { nav.aller(Ecran.Archive) },
                        onParametres = { nav.aller(Ecran.Parametres) },
                    )
                    Ecran.Prets -> PretsEcran(
                        onElement = { nav.aller(Ecran.Actions, it) },
                        onNouveau = { nav.aller(Ecran.Nouveau) },
                        onArchive = { nav.aller(Ecran.Archive) },
                        onParametres = { nav.aller(Ecran.Parametres) },
                    )
                    Ecran.Actions -> ActionsEcran(
                        idElement = etape.id,
                        onRetour = { nav.retour() },
                        onModifier = { nav.aller(Ecran.Nouveau, etape.id) },
                        onApresAction = { nav.repartirDePrets() },
                        onArchive = { nav.aller(Ecran.Archive) },
                        onParametres = { nav.aller(Ecran.Parametres) },
                    )
                    Ecran.Parametres -> ParametresEcran(onRetour = { nav.retour() })
                    Ecran.Archive -> ArchiveEcran(
                        onRetour = { nav.retour() },
                        onElement = { nav.aller(Ecran.Actions, it) },
                    )
                }
            }
        }
    }

    // The app is already open and a shortcut, the tile or the widget was used
    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        ouvrirDepuis(intent)
    }

    private fun ouvrirDepuis(intent: Intent) {
        when (intent.action) {
            ACTION_NOUVEAU -> nav.ouvrirNouveau()
            ACTION_PRETS -> nav.repartirDePrets()
        }
    }
}
