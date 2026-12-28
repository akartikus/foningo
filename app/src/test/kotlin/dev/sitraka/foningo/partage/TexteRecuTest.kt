package dev.sitraka.foningo.partage

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TexteRecuTest {
    @Test fun rienDuTout() = assertNull(assembler(null, null))
    @Test fun espacesSeulement() = assertNull(assembler("  ", "\n"))
    @Test fun texteSeul() = assertEquals("https://youtu.be/x", assembler(" https://youtu.be/x \n", null))
    @Test fun titreEtLien() = assertEquals("Super astuce\nhttps://youtu.be/x", assembler("https://youtu.be/x", "Super astuce"))
    @Test fun titreDejaDansLeTexte() = assertEquals("Super astuce https://youtu.be/x", assembler("Super astuce https://youtu.be/x", "Super astuce"))
    @Test fun titreSeul() = assertEquals("Super astuce", assembler(null, "Super astuce"))
}
