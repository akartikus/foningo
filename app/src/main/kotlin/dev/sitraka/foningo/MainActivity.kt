package dev.sitraka.foningo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import dev.sitraka.foningo.nouveau.NouveauEcran
import dev.sitraka.foningo.theme.NomTheme
import dev.sitraka.foningo.theme.ThemeFoningo

enum class Ecran { Nouveau, Prets, Parametres }

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Theme choice comes with ticket 7
            ThemeFoningo(NomTheme.BleuPigeon) {
                var ecran by rememberSaveable { mutableStateOf(Ecran.Nouveau) }
                when (ecran) {
                    Ecran.Nouveau -> NouveauEcran()
                    Ecran.Prets -> Unit
                    Ecran.Parametres -> Unit
                }
            }
        }
    }
}
