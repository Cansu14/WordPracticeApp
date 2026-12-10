package com.example.wordpracticeapp.domain.words

import com.example.wordpracticeapp.common.network.isLikelyNetworkError

fun Throwable.toWordsLoadError(): WordsLoadError =
    if (isLikelyNetworkError()) WordsLoadError.Network else WordsLoadError.Unknown(this)