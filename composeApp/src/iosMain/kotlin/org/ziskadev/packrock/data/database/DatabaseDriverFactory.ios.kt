package org.ziskadev.packrock.data.database

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import org.ziskadev.packrock.db.PackrockDatabase

actual fun createDriver(): SqlDriver {
    return NativeSqliteDriver(
        schema = PackrockDatabase.Schema,
        name = "packrock.db"
    )
}