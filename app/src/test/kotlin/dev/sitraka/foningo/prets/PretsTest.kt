package dev.sitraka.foningo.prets

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PretsTest {
    @Test fun lienHttp() = assertEquals(TypeElement.Lien, typeDe("Voir https://exemple.fr/astuce"))
    @Test fun lienWww() = assertEquals(TypeElement.Lien, typeDe("www.exemple.fr"))
    @Test fun lienDansLongTexte() = assertEquals(TypeElement.Lien, typeDe("a\nb\nhttp://x.io"))
    @Test fun phraseCourte() = assertEquals(TypeElement.Idee, typeDe("Appeler le secrétariat"))
    @Test fun plusieursLignes() = assertEquals(TypeElement.Note, typeDe("Une ligne\nUne autre"))
    @Test fun texteLong() = assertEquals(TypeElement.Note, typeDe("a".repeat(81)))
    @Test fun sautFinalIgnore() = assertEquals(TypeElement.Idee, typeDe("Court\n"))

    @Test fun titrePremiereLigne() = assertEquals("Titre", titreDe("\n  Titre  \nSuite"))
    @Test fun titreVide() = assertEquals("", titreDe("  \n "))

    @Test fun accentsIgnores() = assertTrue(correspond("Réunion à l'école", "ecole"))
    @Test fun majusculesIgnorees() = assertTrue(correspond("Kotlin", "KOTLIN"))
    @Test fun requeteAvecAccent() = assertTrue(correspond("eleve", "Élève"))
    @Test fun requeteVideToutAffiche() = assertTrue(correspond("n'importe quoi", "  "))
    @Test fun absent() = assertFalse(correspond("Kotlin", "java"))
}
