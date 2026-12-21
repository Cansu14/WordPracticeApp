package com.example.wordpracticeapp.domain.setnote

import com.example.wordpracticeapp.common.network.isLikelyNetworkError

fun Throwable.toSetNoteError(): SetNoteError =
    if (isLikelyNetworkError()) SetNoteError.Network else SetNoteError.Unknown(this)
