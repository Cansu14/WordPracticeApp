package com.example.wordpracticeapp.domain.words

sealed class WordsLoadError {
    data object Network : WordsLoadError()

    data class Unknown(val cause: Throwable? = null) : WordsLoadError()
}