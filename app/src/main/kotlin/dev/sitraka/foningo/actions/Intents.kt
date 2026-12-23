package dev.sitraka.foningo.actions

import android.content.Intent
import android.provider.CalendarContract
import androidx.core.net.toUri

// Android apps that can take a task. Several may be installed.
val APPS_TACHES = listOf(
    "com.google.android.apps.tasks",
    "com.microsoft.todos",
    "com.todoist",
    "com.ticktick.task",
    "com.samsung.android.app.reminder",
    "com.anydo",
)

// paquet = send to this app only (used by the Recents row)
fun intentSms(texte: String, paquet: String? = null) =
    Intent(Intent.ACTION_SENDTO, "smsto:".toUri()).putExtra("sms_body", texte).apply { paquet?.let { setPackage(it) } }

fun intentEmail(texte: String, paquet: String? = null): Intent {
    val c = courrier(texte)
    return Intent(Intent.ACTION_SENDTO, "mailto:".toUri())
        .putExtra(Intent.EXTRA_SUBJECT, c.objet)
        .putExtra(Intent.EXTRA_TEXT, c.corps)
        .apply { paquet?.let { setPackage(it) } }
}

// An all-day event: Android calendars expect midnight UTC for those
fun intentCalendrier(texte: String, debutUtcMs: Long, paquet: String? = null): Intent {
    val c = courrier(texte)
    return Intent(Intent.ACTION_INSERT, CalendarContract.Events.CONTENT_URI)
        .putExtra(CalendarContract.Events.TITLE, c.objet)
        .putExtra(CalendarContract.Events.DESCRIPTION, c.corps)
        .putExtra(CalendarContract.Events.ALL_DAY, true)
        .putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, debutUtcMs)
        .putExtra(CalendarContract.EXTRA_EVENT_END_TIME, debutUtcMs)
        .apply { paquet?.let { setPackage(it) } }
}

fun intentTexte(texte: String, paquet: String? = null): Intent =
    Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, texte)
        paquet?.let { setPackage(it) }
    }

fun intentLien(lien: String) = Intent(Intent.ACTION_VIEW, lien.toUri())

fun intentWhatsApp(texte: String) = intentTexte(texte, "com.whatsapp")
