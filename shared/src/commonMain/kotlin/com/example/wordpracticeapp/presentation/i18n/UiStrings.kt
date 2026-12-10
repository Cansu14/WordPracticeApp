package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.language.UiLanguage

data class UiStrings(
    val homeTitle: String,
    val homeSubtitle: String,
    val homeStartPracticeLabel: String,
)

fun uiStrings(language: UiLanguage): UiStrings = when (language.code) {
    UiLanguage.Turkish.code -> UiStrings(
        homeTitle = "Kelime Pratiği",
        homeSubtitle = "Günlük kelime setlerinle pratik yap.",
        homeStartPracticeLabel = "Pratiğe başla",
    )
    else -> UiStrings(
        homeTitle = "Word Practice",
        homeSubtitle = "Practice with your daily word sets.",
        homeStartPracticeLabel = "Start practice",
    )
}