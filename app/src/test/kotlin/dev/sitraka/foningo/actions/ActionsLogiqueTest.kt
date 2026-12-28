package dev.sitraka.foningo.actions

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ActionsLogiqueTest {
    // E-mail
    @Test fun courrierLigneEtSuite() {
        val c = courrier("Objet\nLe reste\nde la note")
        assertEquals("Objet", c.objet)
        assertEquals("Le reste\nde la note", c.corps)
    }
    @Test fun courrierUneLigne() {
        val c = courrier("Juste une ligne")
        assertEquals("Juste une ligne", c.objet)
        assertEquals("", c.corps)
    }
    @Test fun courrierPremiereLigneTresLongue() {
        val longue = "mot ".repeat(40)
        val c = courrier(longue + "\nSuite")
        assertTrue(c.objet.length <= 81 && c.objet.endsWith("…"))
        assertEquals(longue + "\nSuite", c.corps)
    }

    @Test fun mailtoPorteObjetEtCorps() = assertEquals(
        "mailto:a.b%2Bc@x.fr?subject=Objet%20%26%20co&body=1%20%2B%201%0D%0Asuite",
        adresseMailto("a.b+c@x.fr", courrier("Objet & co\n1 + 1\nsuite")),
    )
    @Test fun mailtoSansContact() =
        assertEquals("mailto:?subject=Idee&body=", adresseMailto("", courrier("Idee")))

    // Links
    @Test fun lienHttps() = assertEquals("https://a.fr/x?y=1", premierLien("Voir https://a.fr/x?y=1 merci"))
    @Test fun lienWwwDevientHttps() = assertEquals("https://www.a.fr", premierLien("www.a.fr"))
    @Test fun ponctuationFinaleRetiree() = assertEquals("https://a.fr", premierLien("(https://a.fr)."))
    @Test fun plusieursLiensPremier() = assertEquals("https://un.fr", premierLien("https://un.fr puis https://deux.fr"))
    @Test fun pasDeLien() = assertNull(premierLien("rien ici"))

    // Transformations
    @Test fun majuscules() = assertEquals("ÉCOLE", appliquer("école", Transformation.Majuscules))
    @Test fun minuscules() = assertEquals("école", appliquer("ÉCOLE", Transformation.Minuscules))
    @Test fun uneLigne() = assertEquals("a b c", appliquer(" a\n\n b \nc", Transformation.UneLigne))
    @Test fun espacesEnTrop() = assertEquals("a b\n\nc", appliquer("a    b  \n\n\n\nc  ", Transformation.EspacesEnTrop))
    @Test fun puces() = assertEquals("- a\n- b\n- c", appliquer("a\n\n- b\n c", Transformation.Puces))

    // Action list
    @Test fun favoritesParDefaut() =
        assertEquals(listOf(Action.Sms, Action.Email, Action.Calendrier, Action.Tache), ListeActions.parDefaut.favorites)
    @Test fun markdownInactifParDefaut() =
        assertTrue(Action.MarkdownNouveau !in ListeActions.parDefaut.visibles)
    @Test fun deplacerChangeLesFavorites() {
        val l = ListeActions.parDefaut.deplacer(4, 0)
        assertEquals(Action.WhatsApp, l.favorites.first())
    }
    @Test fun desactiverRetireDeLaBarre() {
        val l = ListeActions.parDefaut.basculer(Action.Sms)
        assertEquals(Action.Email, l.favorites.first())
        assertEquals(Action.WhatsApp, l.favorites.last())
    }
    @Test fun allerRetourEnTexte() {
        val l = ListeActions.parDefaut.deplacer(2, 5).basculer(Action.Tache)
        assertEquals(l, ListeActions.depuisTexte(l.enTexte()))
    }
    @Test fun texteInconnuOuAbsent() {
        assertEquals(ListeActions.parDefaut, ListeActions.depuisTexte(null))
        assertEquals(ListeActions.parDefaut, ListeActions.depuisTexte("n'importe quoi"))
    }
    @Test fun nomInconnuIgnoreEtActionNouvelleAjoutee() {
        val l = ListeActions.depuisTexte("Email,Fantome,Sms|Email,Fantome")
        assertEquals(listOf(Action.Email, Action.Sms), l.ordre.take(2))
        assertEquals(Action.entries.size, l.ordre.size)
        assertTrue(Action.Email in l.actives)
        assertTrue(Action.Sms !in l.actives)
        assertTrue(Action.Copier in l.actives) // new action, on by default
    }
}
