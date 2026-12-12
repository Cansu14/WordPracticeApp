package com.example.wordpracticeapp.domain.home

sealed class HomeLoadError {
    data object Network : HomeLoadError()

    data class Unknown(val cause: Throwable? = null) : HomeLoadError()
}