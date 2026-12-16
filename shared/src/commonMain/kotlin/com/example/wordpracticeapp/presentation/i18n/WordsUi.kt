package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.words.WordsLoadError

fun UiStrings.wordsVisibleCountLabel(count: Int): String {
    val pattern = if (count == 1) wordsSingleWordLabel else wordsMultipleWordsLabel
    return pattern.replace("%d", count.toString())
}

fun UiStrings.wordsLoadErrorMessage(error: WordsLoadError): String = when (error) {
    WordsLoadError.Network -> wordsLoadErrorNetwork
    is WordsLoadError.Unknown -> wordsLoadErrorUnknown
}

fun UiStrings.wordsNoResultsMessage(query: String): String =
    wordsNoResultsMessageFormat.replace("%s", query.trim())