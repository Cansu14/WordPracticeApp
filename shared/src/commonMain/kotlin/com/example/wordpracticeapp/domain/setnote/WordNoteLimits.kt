package com.example.wordpracticeapp.domain.setnote

object WordNoteLimits {
    const val MAX_LENGTH = 140
}

fun String.normalizedWordNoteOrNull(): String? {
    val trimmed = trim()
    return trimmed.takeIf { it.isNotEmpty() }
}
