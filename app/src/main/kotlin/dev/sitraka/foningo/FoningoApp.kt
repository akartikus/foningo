package dev.sitraka.foningo

import android.app.Application
import androidx.room.Room
import dev.sitraka.foningo.donnees.BaseDeDonnees

class FoningoApp : Application() {
    // One database for the whole app, created on first use
    val base: BaseDeDonnees by lazy {
        Room.databaseBuilder(this, BaseDeDonnees::class.java, "foningo.db").build()
    }
}
