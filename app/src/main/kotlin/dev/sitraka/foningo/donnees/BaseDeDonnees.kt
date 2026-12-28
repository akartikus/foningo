package dev.sitraka.foningo.donnees

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Element::class, Destination::class], version = 2)
abstract class BaseDeDonnees : RoomDatabase() {
    abstract fun elementDao(): ElementDao
    abstract fun destinationDao(): DestinationDao
}
