package com.example.wordpracticeapp.domain.addword

sealed interface WordTranslationResolveResult {
    data class Resolved(
        val translation: String,
        val poolWordId: String,
    ) : WordTranslationResolveResult

    data object Missing : WordTranslationResolveResult
}