package dev.sitraka.foningo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import dev.sitraka.foningo.actions.ActionsEcran
import dev.sitraka.foningo.archive.ArchiveEcran
import dev.sitraka.foningo.nouveau.NouveauEcran
import dev.sitraka.foningo.parametres.ParametresEcran
import dev.sitraka.foningo.prets.PretsEcran
import dev.sitraka.foningo.theme.NomTheme
import dev.sitraka.foningo.theme.ThemeFoningo

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Theme choice comes with ticket 7
            ThemeFoningo(NomTheme.BleuPigeon) {
                val nav: Navigation = viewModel()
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
}
