package com.example.wordpracticeapp.domain.practice

enum class PracticeLanguageDirection {
    WordToTranslation,
    TranslationToWord,
}

fun PracticeLanguageDirection.toSegmentIndex(): Int = when (this) {
    PracticeLanguageDirection.WordToTranslation -> 0
    PracticeLanguageDirection.TranslationToWord -> 1
}

fun practiceLanguageDirectionFromSegmentIndex(index: Int): PracticeLanguageDirection = when (index) {
    0 -> PracticeLanguageDirection.WordToTranslation
    1 -> PracticeLanguageDirection.TranslationToWord
    else -> PracticeLanguageDirection.WordToTranslation
}