package com.example.kbjuu

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform