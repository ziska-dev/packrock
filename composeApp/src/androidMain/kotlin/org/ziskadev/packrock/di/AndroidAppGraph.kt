package org.ziskadev.packrock.di

import dev.zacsweers.metro.DependencyGraph
import dev.zacsweers.metro.Provides
import org.ziskadev.packrock.data.database.createDriver
import org.ziskadev.packrock.db.PackrockDatabase

@DependencyGraph
interface AndroidAppGraph : AppGraph {
    @Provides fun provideDatabase(): PackrockDatabase = PackrockDatabase(createDriver())
}