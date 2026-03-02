package org.example.favoriteplacespro

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform