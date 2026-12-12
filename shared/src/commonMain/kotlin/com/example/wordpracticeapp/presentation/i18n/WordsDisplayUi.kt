package com.example.wordpracticeapp.presentation.i18n

fun UiStrings.wordTranslationDisplay(translation: String): String {
    return translation.trim().ifEmpty { wordsTranslationPending }
}