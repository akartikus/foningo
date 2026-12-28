package dev.sitraka.foningo.actions

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import dev.sitraka.foningo.R

// archive = the item leaves Prets once the other app opens (docs/reference.md, section 5)
enum class Action(@DrawableRes val icone: Int, @StringRes val label: Int, val archive: Boolean) {
    Sms(R.drawable.ic_sms, R.string.action_sms, true),
    Email(R.drawable.ic_mail, R.string.action_email, true),
    Calendrier(R.drawable.ic_calendar_month, R.string.action_calendrier, true),
    Tache(R.drawable.ic_check_box, R.string.action_tache, true),
    WhatsApp(R.drawable.ic_forum, R.string.action_whatsapp, true),
    Partager(R.drawable.ic_ios_share, R.string.partager, true),
    Copier(R.drawable.ic_content_copy, R.string.copier, false),
    OuvrirLien(R.drawable.ic_open_in_new, R.string.action_ouvrir_lien, false),
    Transformations(R.drawable.ic_text_fields, R.string.action_transformations, false),
    MarkdownNouveau(R.drawable.ic_markdown_document, R.string.action_markdown_nouveau, true),
    MarkdownAjouter(R.drawable.ic_markdown_paste, R.string.action_markdown_ajouter, true),
}
