package com.example.wordpracticeapp.data.practice

import com.example.wordpracticeapp.domain.practice.PracticeCardCount
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.domain.practice.PracticeSessionConfig

private const val FIELD_SEPARATOR = "|"

internal object PracticeSessionConfigCodec {
    private const val STORAGE_KEY = "practice_session_config_v1"

    fun storageKey(): String = STORAGE_KEY

    fun encode(config: PracticeSessionConfig): String = listOf(
        config.languageDirection.name,
        config.challengeMode.name,
        config.cardCount.name,
    ).joinToString(FIELD_SEPARATOR)

    fun decode(raw: String?): PracticeSessionConfig? {
        if (raw.isNullOrBlank()) return null
        val fields = raw.split(FIELD_SEPARATOR)
        if (fields.size != 3) return null
        return runCatching {
            PracticeSessionConfig(
                languageDirection = PracticeLanguageDirection.valueOf(fields[0]),
                challengeMode = PracticeChallengeMode.valueOf(fields[1]),
                cardCount = PracticeCardCount.valueOf(fields[2]),
            )
        }.getOrNull()
    }
}