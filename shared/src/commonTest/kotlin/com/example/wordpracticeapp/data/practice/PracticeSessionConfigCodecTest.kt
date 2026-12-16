package com.example.wordpracticeapp.data.practice

import com.example.wordpracticeapp.domain.practice.PracticeCardCount
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.domain.practice.PracticeSessionConfig
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class PracticeSessionConfigCodecTest {
    @Test
    fun encodeDecode_roundTrip() {
        val config = PracticeSessionConfig(
            languageDirection = PracticeLanguageDirection.TranslationToWord,
            challengeMode = PracticeChallengeMode.Writing,
            cardCount = PracticeCardCount.Fifty,
        )
        val encoded = PracticeSessionConfigCodec.encode(config)
        assertEquals(config, PracticeSessionConfigCodec.decode(encoded))
    }

    @Test
    fun decode_invalid_returnsNull() {
        assertNull(PracticeSessionConfigCodec.decode("not-valid"))
    }
}