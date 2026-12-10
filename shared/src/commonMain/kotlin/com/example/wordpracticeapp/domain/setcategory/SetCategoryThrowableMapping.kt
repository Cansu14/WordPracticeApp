package com.example.wordpracticeapp.domain.setcategory

import com.example.wordpracticeapp.common.network.isLikelyNetworkError

fun Throwable.toSetCategoryLoadError(): SetCategoryLoadError =
    if (isLikelyNetworkError()) SetCategoryLoadError.Network else SetCategoryLoadError.Unknown(this)