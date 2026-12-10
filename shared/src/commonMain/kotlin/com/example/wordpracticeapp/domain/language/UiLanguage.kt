package com.example.wordpracticeapp.domain.language

import kotlin.jvm.JvmInline

@JvmInline
value class UiLanguage(val code: String) {
    companion object {
        val English = UiLanguage("en")
        val Turkish = UiLanguage("tr")

        fun fromCode(code: String?): UiLanguage? =
            code?.trim()?.lowercase()?.takeIf { it.isNotEmpty() }?.let(::UiLanguage)
    }
}