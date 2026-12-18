package com.example.wordpracticeapp.presentation.practice.gameplay

enum class PracticeAnswerOutcome {
    Correct,
    Wrong,
    NotAnswered,
}

/**
 * Case-insensitive compare that stays correct for Turkish i/İ/ı/I on a tr locale device.
 * [String.equals] with ignoreCase uses the default locale and breaks those pairs.
 */
fun answersMatch(left: String, right: String): Boolean =
    normalizePracticeAnswer(left) == normalizePracticeAnswer(right)

internal fun normalizePracticeAnswer(value: String): String =
    buildString(value.trim().length) {
        for (ch in value.trim()) {
            append(
                when (ch) {
                    'İ', 'I', 'i', 'ı' -> 'i'
                    'Ü', 'ü' -> 'ü'
                    'Ö', 'ö' -> 'ö'
                    'Ş', 'ş' -> 'ş'
                    'Ğ', 'ğ' -> 'ğ'
                    'Ç', 'ç' -> 'ç'
                    else -> ch.lowercaseChar()
                },
            )
        }
    }
