package org.ziskadev.packrock

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform