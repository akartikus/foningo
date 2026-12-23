package dev.sitraka.foningo.donnees

import androidx.room.Entity
import androidx.room.PrimaryKey

// One note. archiveLe is null while the item is still in Prets
@Entity(tableName = "element")
data class Element(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val texte: String,
    val creeLe: Long,
    val modifieLe: Long,
    val archiveLe: Long? = null,
)
