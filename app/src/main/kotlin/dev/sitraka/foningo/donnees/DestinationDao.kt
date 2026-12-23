package dev.sitraka.foningo.donnees

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DestinationDao {
    // Same action and same place: replaced, so it moves to the front
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun noter(destination: Destination)

    @Query("SELECT * FROM destination ORDER BY dernierUsage DESC LIMIT :limite")
    fun observerRecents(limite: Int): Flow<List<Destination>>
}
