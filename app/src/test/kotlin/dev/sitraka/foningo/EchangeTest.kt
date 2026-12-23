package dev.sitraka.foningo

import dev.sitraka.foningo.donnees.Element
import dev.sitraka.foningo.donnees.ImportInvalide
import dev.sitraka.foningo.donnees.enJson
import dev.sitraka.foningo.donnees.enMarkdown
import dev.sitraka.foningo.donnees.enTexte
import dev.sitraka.foningo.donnees.lireJson
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import java.time.ZoneOffset

class EchangeTest {
    private val notes = listOf(
        Element(2, "Deuxième\navec \"guillemets\" et accents é", 2_000, 3_000, 4_000),
        Element(1, "Première", 1_000, 1_000, null),
    )

    @Test fun jsonRendLesMemesNotes() {
        val lues = lireJson(enJson(notes))
        // Ids are given again by the database
        assertEquals(notes.map { it.copy(id = 0) }, lues)
    }

    @Test fun jsonVideEstValide() {
        assertEquals(emptyList<Element>(), lireJson(enJson(emptyList())))
    }

    @Test fun fichierQuiNEstPasFoningoEstRefuse() {
        assertThrows(ImportInvalide::class.java) { lireJson("""{"elements":[]}""") }
        assertThrows(ImportInvalide::class.java) { lireJson("pas du json") }
    }

    @Test fun uneNoteInvalideRefuseToutLeFichier() {
        val mauvais = """{"format":"foningo","version":1,"elements":[
            {"texte":"ok","creeLe":1},{"texte":"sans date"}]}"""
        assertThrows(ImportInvalide::class.java) { lireJson(mauvais) }
    }

    @Test fun versionInconnueEstRefusee() {
        assertThrows(ImportInvalide::class.java) { lireJson("""{"format":"foningo","version":99,"elements":[]}""") }
    }

    @Test fun texteSepareLesNotes() {
        assertEquals("Un\n\n----\n\nDeux\n", enTexte(listOf(Element(1, "Un", 0, 0), Element(2, " Deux\n", 0, 0))))
    }

    @Test fun markdownMetLaDateEnTitre() {
        val md = enMarkdown(listOf(Element(1, "Salut", 0, 0)), ZoneOffset.UTC)
        assertEquals("## 1970-01-01 00:00\n\nSalut\n", md)
    }
}
