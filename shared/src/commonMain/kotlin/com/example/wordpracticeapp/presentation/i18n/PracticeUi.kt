package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.words.WordsLoadError

fun UiStrings.practiceLoadErrorMessage(error: WordsLoadError): String = when (error) {
    WordsLoadError.Network -> practiceLoadErrorNetwork
    is WordsLoadError.Unknown -> practiceLoadErrorUnknown
}