package com.example.wordpracticeapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

expect fun deviceLanguageCode(): String?
