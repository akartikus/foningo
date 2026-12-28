package dev.sitraka.foningo.donnees

import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

// Export and import of the notes. Pure text in, pure text out: no file or database here.

private const val FORMAT = "foningo"
private const val VERSION = 1
private val FORMAT_DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")

// Plain text: notes one after the other, a line of dashes between them
fun enTexte(elements: List<Element>): String =
    elements.joinToString("\n\n----\n\n") { it.texte.trim() } + "\n"

// Markdown: one title per note (its date), then the text
fun enMarkdown(elements: List<Element>, zone: ZoneId = ZoneId.systemDefault()): String =
    elements.joinToString("\n") {
        val date = FORMAT_DATE.format(Instant.ofEpochMilli(it.creeLe).atZone(zone))
        "## $date\n\n${it.texte.trim()}\n"
    }

// JSON keeps everything needed to get the same lists back
fun enJson(elements: List<Element>): String {
    val liste = JSONArray()
    elements.forEach {
        liste.put(
            JSONObject()
                .put("texte", it.texte)
                .put("creeLe", it.creeLe)
                .put("modifieLe", it.modifieLe)
                .put("archiveLe", it.archiveLe ?: JSONObject.NULL),
        )
    }
    return JSONObject().put("format", FORMAT).put("version", VERSION).put("elements", liste).toString(2)
}

class ImportInvalide(message: String) : Exception(message)

// Reads the whole file before anything is written: one bad note refuses the file.
// New ids are given by the database, so existing notes are never overwritten.
fun lireJson(texte: String): List<Element> {
    try {
        val racine = JSONObject(texte)
        if (racine.optString("format") != FORMAT) throw ImportInvalide("not a Foningo file")
        if (racine.optInt("version", 0) !in 1..VERSION) throw ImportInvalide("unknown version")
        val liste = racine.getJSONArray("elements")
        return List(liste.length()) { i ->
            val o = liste.getJSONObject(i)
            val cree = o.getLong("creeLe")
            Element(
                texte = o.getString("texte"),
                creeLe = cree,
                modifieLe = o.optLong("modifieLe", cree),
                archiveLe = if (o.isNull("archiveLe")) null else o.getLong("archiveLe"),
            )
        }
    } catch (e: JSONException) {
        throw ImportInvalide(e.message ?: "bad JSON")
    }
}
