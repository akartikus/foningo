package dev.sitraka.foningo.donnees

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

// A place the user sent a note to, shown in the "Recents" row.
// cle = package name of the app, or address of the Markdown file. nom = what is shown.
@Entity(tableName = "destination", indices = [Index(value = ["action", "cle"], unique = true)])
data class Destination(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val action: String,
    val cle: String,
    val nom: String,
    val dernierUsage: Long,
)
