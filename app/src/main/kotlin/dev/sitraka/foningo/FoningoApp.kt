package dev.sitraka.foningo

import android.app.Application
import androidx.room.Room
import androidx.glance.appwidget.updateAll
import dev.sitraka.foningo.surfaces.FoningoWidget
import dev.sitraka.foningo.ui.Annulations
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import dev.sitraka.foningo.donnees.Archivage
import dev.sitraka.foningo.donnees.BaseDeDonnees
import dev.sitraka.foningo.donnees.MIGRATION_1_2
import dev.sitraka.foningo.donnees.Reglages

class FoningoApp : Application() {

    override fun onCreate() {
        super.onCreate()
        // The widget shows Prets and the theme colors: redraw it when either changes
        portee.launch {
            combine(base.elementDao().observerPrets(), reglages.theme) { _, _ -> }
                .collect { FoningoWidget().updateAll(this@FoningoApp) }
        }
    }

    // One database for the whole app, created on first use
    val base: BaseDeDonnees by lazy {
        Room.databaseBuilder(this, BaseDeDonnees::class.java, "foningo.db")
            .addMigrations(MIGRATION_1_2)
            .build()
    }

    val reglages: Reglages by lazy { Reglages(this) }

    // Work that must finish even if the screen that started it is gone
    private val portee = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    val annulations = Annulations()

    val archivage: Archivage by lazy { Archivage(base.elementDao(), annulations, portee) }
}
