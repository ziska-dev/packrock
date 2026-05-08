package org.ziskadev.packrock

import android.app.Application
import dev.zacsweers.metro.createGraph
import org.ziskadev.packrock.data.database.AppContext
import org.ziskadev.packrock.di.AndroidAppGraph

class PackrockApplication : Application() {

    lateinit var appGraph: AndroidAppGraph

    override fun onCreate() {
        super.onCreate()
        AppContext.application = this
        appGraph = createGraph<AndroidAppGraph>()
    }
}