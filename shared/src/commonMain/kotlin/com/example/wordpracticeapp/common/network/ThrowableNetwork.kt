package com.example.wordpracticeapp.common.network

import io.ktor.client.network.sockets.SocketTimeoutException

fun Throwable.isLikelyNetworkError(): Boolean = when (this) {
    is SocketTimeoutException -> true
    else -> message?.contains("network", ignoreCase = true) == true ||
        message?.contains("connection", ignoreCase = true) == true
}