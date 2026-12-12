package com.example.wordpracticeapp.domain.addword

sealed interface WordTranslationResolveResult {
    data class Resolved(
        val translation: String,
        /** Null when preview translated without persisting to `pool_words`. */
        val poolWordId: String?,
    ) : WordTranslationResolveResult

    data object Missing : WordTranslationResolveResult
}
