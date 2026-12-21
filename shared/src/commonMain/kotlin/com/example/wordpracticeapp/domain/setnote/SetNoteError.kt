package com.example.wordpracticeapp.domain.setnote

sealed class SetNoteError {
    data object TooLong : SetNoteError()

    data object Network : SetNoteError()

    data class Unknown(val cause: Throwable? = null) : SetNoteError()
}
