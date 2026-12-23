package dev.sitraka.foningo.donnees

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ElementDao {
    @Insert
    suspend fun inserer(element: Element): Long

    // Puts back a deleted item with the same id (undo)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun reinserer(element: Element)

    @Query("UPDATE element SET archiveLe = :quand WHERE id = :id")
    suspend fun archiver(id: Long, quand: Long)

    @Query("UPDATE element SET archiveLe = NULL WHERE id = :id")
    suspend fun restaurer(id: Long)

    @Query("DELETE FROM element WHERE id = :id")
    suspend fun supprimer(id: Long)

    @Query("SELECT * FROM element WHERE archiveLe IS NOT NULL AND TRIM(texte) != '' ORDER BY archiveLe DESC")
    fun observerArchive(): Flow<List<Element>>

    @Query("DELETE FROM element WHERE archiveLe IS NOT NULL")
    suspend fun viderArchive()

    @Update
    suspend fun modifier(element: Element)

    @Query("SELECT * FROM element WHERE id = :id")
    suspend fun trouver(id: Long): Element?

    @Query("SELECT * FROM element WHERE id = :id")
    fun observer(id: Long): Flow<Element?>

    // Used to avoid adding the same shared text twice
    @Query("SELECT id FROM element WHERE archiveLe IS NULL AND texte = :texte LIMIT 1")
    suspend fun idIdentique(texte: String): Long?

    // Empty drafts are never shown
    @Query("SELECT * FROM element WHERE archiveLe IS NULL AND TRIM(texte) != '' ORDER BY creeLe DESC")
    fun observerPrets(): Flow<List<Element>>

    @Query("DELETE FROM element WHERE TRIM(texte) = ''")
    suspend fun supprimerVides()

    // Export: Prets only, or everything with the archive
    @Query("SELECT * FROM element WHERE archiveLe IS NULL AND TRIM(texte) != '' ORDER BY creeLe DESC")
    suspend fun listerPrets(): List<Element>

    @Query("SELECT * FROM element WHERE TRIM(texte) != '' ORDER BY creeLe DESC")
    suspend fun listerTous(): List<Element>

    // Import: a note already here (same text, same creation time) is not added twice
    @Query("SELECT COUNT(*) FROM element WHERE texte = :texte AND creeLe = :creeLe")
    suspend fun compterIdentiques(texte: String, creeLe: Long): Int
}
