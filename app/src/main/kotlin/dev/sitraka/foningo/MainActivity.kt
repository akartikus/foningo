package dev.sitraka.foningo

import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.activity.viewModels
import android.content.Intent
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import dev.sitraka.foningo.actions.ActionsEcran
import dev.sitraka.foningo.archive.ArchiveEcran
import dev.sitraka.foningo.nouveau.NouveauEcran
import dev.sitraka.foningo.parametres.ParametresEcran
import dev.sitraka.foningo.prets.PretsEcran
import dev.sitraka.foningo.theme.NomTheme
import dev.sitraka.foningo.theme.ThemeFoningo
import dev.sitraka.foningo.theme.couleursDe

class MainActivity : ComponentActivity() {
    private val nav: Navigation by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Same color as the screen, so no white flash before the first frame
        val reglages0 = (application as FoningoApp).reglages
        window.setBackgroundDrawable(ColorDrawable(couleursDe(reglages0.theme.value).fond.toArgb()))
        // Only the first launch: after a rotation the saved screen is kept
        if (savedInstanceState == null) {
            ouvrirDepuis(intent)
            val reglages = (application as FoningoApp).reglages
            // Plain launch only: shortcuts and the like already chose their screen
            if (intent.action == Intent.ACTION_MAIN && reglages.ouvrirSurPrets.value) nav.repartirDePrets()
        }
        setContent {
            val theme by (application as FoningoApp).reglages.theme.collectAsState()
            val taille by (application as FoningoApp).reglages.tailleTexte.collectAsState()
            LaunchedEffect(theme) {
                window.setBackgroundDrawable(ColorDrawable(couleursDe(theme).fond.toArgb()))
                choisirEcranDemarrage(theme)
            }
            val densite = LocalDensity.current
            // Our factor is applied on top of the system font size
            CompositionLocalProvider(
                LocalDensity provides Density(densite.density, densite.fontScale * taille.facteur),
            ) {
            ThemeFoningo(theme) {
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

    // Android keeps this for the next launches. Android 13 and later only.
    private fun choisirEcranDemarrage(theme: NomTheme) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return
        val style = if (theme == NomTheme.Sombre) R.style.DemarrageSombre else R.style.DemarrageClair
        splashScreen.setSplashScreenTheme(style)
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
