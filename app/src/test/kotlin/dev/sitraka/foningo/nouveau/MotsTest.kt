package dev.sitraka.foningo.nouveau

import org.junit.Assert.assertEquals
import org.junit.Test

class MotsTest {
    @Test fun vide() = assertEquals(0, compterMots(""))
    @Test fun espacesSeulement() = assertEquals(0, compterMots("  \n "))
    @Test fun unMot() = assertEquals(1, compterMots("Bonjour"))
    @Test fun phrase() = assertEquals(12, compterMots("Idée : tester le parsing de dates ce soir à la maison"))
    @Test fun sautsDeLigneEtEspacesMultiples() = assertEquals(3, compterMots(" un\n\ndeux   trois "))
}
