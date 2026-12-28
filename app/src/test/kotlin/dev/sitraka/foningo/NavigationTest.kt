package dev.sitraka.foningo

import androidx.lifecycle.SavedStateHandle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NavigationTest {
    @Test fun ouvreSurNouveau() = assertEquals(Ecran.Nouveau, Navigation(SavedStateHandle()).etape.value.ecran)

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
        assertEquals(Ecran.Actions, nav.etape.value.ecran)
        assertEquals(7L, nav.etape.value.id)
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
        assertEquals(Ecran.Actions, apres.etape.value.ecran)
        assertEquals(5L, apres.etape.value.id)
        apres.retour()
        assertEquals(Ecran.Prets, apres.etape.value.ecran)
    }

    // Bug seen on the emulator: "+" reopened the previous note instead of a blank page
    @Test fun chaqueVisiteAUneCleDifferente() {
        val nav = Navigation(SavedStateHandle())
        nav.retour()
        nav.aller(Ecran.Nouveau)
        val premiere = nav.etape.value.ordre
        nav.retour()
        nav.aller(Ecran.Nouveau)
        assertTrue(nav.etape.value.ordre != premiere)
    }

    @Test fun cleDifferenteMemeApresArretDuSysteme() {
        val etat = SavedStateHandle()
        val avant = Navigation(etat)
        avant.retour()
        avant.aller(Ecran.Nouveau)
        val ancienne = avant.etape.value.ordre
        avant.retour()
        val apres = Navigation(etat)
        apres.aller(Ecran.Nouveau)
        assertTrue(apres.etape.value.ordre != ancienne)
    }

    @Test fun ouvrirNouveauDonnePageBlancheAvecPretsDerriere() {
        val nav = Navigation(SavedStateHandle())
        nav.aller(Ecran.Actions, 4)
        nav.ouvrirNouveau()
        assertEquals(Ecran.Nouveau, nav.etape.value.ecran)
        assertEquals(0L, nav.etape.value.id)
        nav.retour()
        assertEquals(Ecran.Prets, nav.etape.value.ecran)
        assertFalse(nav.peutRevenir)
    }
}
