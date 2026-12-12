package com.example.wordpracticeapp.domain.addword

sealed interface CreateWordError {
    data object EmptyTerm : CreateWordError

    data object Network : CreateWordError

    data object ResolveFailed : CreateWordError

    data object AlreadyInLibrary : CreateWordError

    data class Unknown(val cause: Throwable? = null) : CreateWordError
}