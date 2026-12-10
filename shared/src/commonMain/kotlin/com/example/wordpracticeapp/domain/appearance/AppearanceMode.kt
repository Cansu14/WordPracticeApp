package com.example.wordpracticeapp.domain.appearance

/** Theme choice. [System] follows the device; it is the default. */
enum class AppearanceMode(val key: String) {
    System("system"),
    Light("light"),
    Dark("dark"),
    ;

    companion object {
        val Default: AppearanceMode = System

        fun fromKey(key: String?): AppearanceMode? = entries.firstOrNull { it.key == key }
    }
}