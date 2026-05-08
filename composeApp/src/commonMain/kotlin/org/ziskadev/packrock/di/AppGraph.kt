package org.ziskadev.packrock.di

import org.ziskadev.packrock.db.PackrockDatabase

interface AppGraph {
    val database: PackrockDatabase
}