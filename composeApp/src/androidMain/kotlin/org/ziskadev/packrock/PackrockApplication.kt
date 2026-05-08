package org.ziskadev.packrock

import android.app.Application
import org.ziskadev.packrock.data.AppContext

class PackrockApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        AppContext.application = this
    }
}