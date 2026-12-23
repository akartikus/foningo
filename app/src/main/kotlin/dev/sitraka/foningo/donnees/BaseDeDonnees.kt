package dev.sitraka.foningo.donnees

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Element::class], version = 1)
abstract class BaseDeDonnees : RoomDatabase() {
    abstract fun elementDao(): ElementDao
}
