package dev.sitraka.foningo.actions

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ContactTest {
    @Test
    fun cleContactSeRelit() {
        assertEquals("+261341234567", valeurContact(cleContact("+261341234567")))
    }

    @Test
    fun uneAppN_estPasUnContact() {
        assertNull(valeurContact("com.google.android.gm"))
        assertNull(valeurContact(null))
    }

    @Test
    fun prenomEtInitiale() {
        assertEquals("Annah", prenomDe("Annah Rakoto"))
        assertEquals("Annah", prenomDe("  Annah "))
        assertEquals("A", initialeDe("annah Rakoto"))
    }
}
