package com.rng.mystories

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform