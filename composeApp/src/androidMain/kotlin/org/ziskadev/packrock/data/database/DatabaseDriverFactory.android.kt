package org.ziskadev.packrock.data.database

import android.app.Application
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import org.ziskadev.packrock.db.PackrockDatabase

object AppContext {
    lateinit var application: Application
}

actual fun createDriver(): SqlDriver {
    return AndroidSqliteDriver(
        schema = PackrockDatabase.Schema,
        context = AppContext.application,
        name ="packrock.db"
    )
}