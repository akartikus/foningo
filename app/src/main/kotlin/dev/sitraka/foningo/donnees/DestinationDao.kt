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

    // Old rows for SMS, e-mail and WhatsApp held an app, not a person: not shown any more
    @Query(
        "SELECT * FROM destination " +
            "WHERE action NOT IN ('Sms', 'Email', 'WhatsApp') OR cle LIKE 'contact:%' " +
            "ORDER BY dernierUsage DESC LIMIT :limite",
    )
    fun observerRecents(limite: Int): Flow<List<Destination>>

    @Query("UPDATE destination SET dernierUsage = :maintenant WHERE action = :action AND cle = :cle")
    suspend fun toucher(action: String, cle: String, maintenant: Long)

    // Keep few people on the phone: only the latest ones
    @Query("DELETE FROM destination WHERE id NOT IN (SELECT id FROM destination ORDER BY dernierUsage DESC LIMIT 20)")
    suspend fun garderLesDerniers()
}
