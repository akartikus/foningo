package dev.sitraka.foningo.donnees

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ElementDao {
    @Insert
    suspend fun inserer(element: Element): Long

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
}
