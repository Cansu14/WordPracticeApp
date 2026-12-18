package com.example.wordpracticeapp.presentation.practice.gameplay

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PracticeAnswerOutcomeTest {
    @Test
    fun answersMatch_acceptsTurkishLettersIgnoringCase() {
        assertTrue(answersMatch("dirençli", "DİRENÇLİ"))
        assertTrue(answersMatch("ışık", "IŞIK"))
        assertTrue(answersMatch("üzgün", "ÜZGÜN"))
        assertTrue(answersMatch("çığ", "ÇIĞ"))
    }

    @Test
    fun answersMatch_rejectsDifferentWords() {
        assertFalse(answersMatch("dirençli", "direnç"))
        assertFalse(answersMatch("ışık", "ilik"))
    }
}
