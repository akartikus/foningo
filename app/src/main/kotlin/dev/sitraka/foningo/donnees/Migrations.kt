package dev.sitraka.foningo.donnees

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

// Version 2: the "Recents" table. Items are not touched.
val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS `destination` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                "`action` TEXT NOT NULL, `cle` TEXT NOT NULL, `nom` TEXT NOT NULL, `dernierUsage` INTEGER NOT NULL)",
        )
        db.execSQL(
            "CREATE UNIQUE INDEX IF NOT EXISTS `index_destination_action_cle` ON `destination` (`action`, `cle`)",
        )
    }
}
