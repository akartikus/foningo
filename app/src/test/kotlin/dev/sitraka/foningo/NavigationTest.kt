package dev.sitraka.foningo

import androidx.lifecycle.SavedStateHandle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NavigationTest {
    @Test fun ouvreSurNouveau() = assertEquals(Etape(Ecran.Nouveau), Navigation(SavedStateHandle()).etape.value)

    @Test fun retourDeNouveauVaAPrets() {
        val nav = Navigation(SavedStateHandle())
        assertTrue(nav.retour())
        assertEquals(Ecran.Prets, nav.etape.value.ecran)
        assertFalse(nav.retour())
    }

    @Test fun retourDeParametresRevientOuOnEtait() {
        val nav = Navigation(SavedStateHandle())
        nav.retour()
        nav.aller(Ecran.Actions, 7)
        nav.aller(Ecran.Parametres)
        nav.retour()
        assertEquals(Etape(Ecran.Actions, 7), nav.etape.value)
        nav.retour()
        assertEquals(Ecran.Prets, nav.etape.value.ecran)
    }

    @Test fun repartirDePretsVidePile() {
        val nav = Navigation(SavedStateHandle())
        nav.aller(Ecran.Actions, 3)
        nav.repartirDePrets()
        assertEquals(Ecran.Prets, nav.etape.value.ecran)
        assertFalse(nav.peutRevenir)
    }

    @Test fun pileRetrouveeApresArretDuSysteme() {
        val etat = SavedStateHandle()
        val avant = Navigation(etat)
        avant.retour()
        avant.aller(Ecran.Actions, 5)
        val apres = Navigation(etat)
        assertEquals(Etape(Ecran.Actions, 5), apres.etape.value)
        apres.retour()
        assertEquals(Ecran.Prets, apres.etape.value.ecran)
    }
}
