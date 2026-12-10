package com.example.wordpracticeapp.domain.home

import com.example.wordpracticeapp.common.network.isLikelyNetworkError

fun Throwable.toHomeLoadError(): HomeLoadError =
    if (isLikelyNetworkError()) HomeLoadError.Network else HomeLoadError.Unknown(this)