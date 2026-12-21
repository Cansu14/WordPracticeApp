package com.example.wordpracticeapp.domain.mastery

import kotlin.test.Test
import kotlin.test.assertEquals

class WordMasteryTest {
    @Test
    fun correctBelowSoftCapAddsOne() {
        assertEquals(1.0, WordMastery.apply(0.0, correct = true))
        assertEquals(76.0, WordMastery.apply(75.0, correct = true))
    }

    @Test
    fun correctAboveSoftCapAddsHalf() {
        assertEquals(76.5, WordMastery.apply(76.0, correct = true))
        assertEquals(77.0, WordMastery.apply(76.5, correct = true))
    }

    @Test
    fun wrongSubtractsOneWithFloor() {
        assertEquals(74.0, WordMastery.apply(75.0, correct = false))
        assertEquals(0.0, WordMastery.apply(0.5, correct = false))
        assertEquals(0.0, WordMastery.apply(0.0, correct = false))
    }

    @Test
    fun scoreCapsAtOneHundred() {
        assertEquals(100.0, WordMastery.apply(100.0, correct = true))
        assertEquals(100.0, WordMastery.apply(99.5, correct = true))
        assertEquals(100.0, WordMastery.apply(99.0, correct = true))
    }

    @Test
    fun displayPercentShowsIntegerOnly() {
        assertEquals(0, WordMastery.displayPercent(0.0))
        assertEquals(75, WordMastery.displayPercent(75.0))
        assertEquals(76, WordMastery.displayPercent(76.0))
        assertEquals(76, WordMastery.displayPercent(76.5))
        assertEquals(100, WordMastery.displayPercent(100.0))
    }
}
