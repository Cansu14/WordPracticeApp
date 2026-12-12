package com.example.wordpracticeapp.domain.addword

import com.example.wordpracticeapp.common.network.isLikelyNetworkError
import io.github.jan.supabase.exceptions.RestException

fun Throwable.toCreateWordError(): CreateWordError {
    if (isLikelyNetworkError()) return CreateWordError.Network
    val rest = this as? RestException ?: cause as? RestException
    val message = (rest?.message ?: message)?.lowercase().orEmpty()
    if (
        message.contains("duplicate") ||
        message.contains("unique constraint") ||
        message.contains("user_words_user_source_pool_unique")
    ) {
        return CreateWordError.AlreadyInLibrary
    }
    return CreateWordError.Unknown(this)
}