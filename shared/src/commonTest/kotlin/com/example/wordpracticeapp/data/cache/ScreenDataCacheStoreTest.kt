package com.example.wordpracticeapp.data.cache

import com.example.wordpracticeapp.data.local.MemoryStringStore
import com.example.wordpracticeapp.domain.home.HomeSummary
import com.example.wordpracticeapp.domain.home.UserWordCard
import com.example.wordpracticeapp.domain.home.WordOfTheDay
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class ScreenDataCacheStoreTest {
    private val store = ScreenDataCacheStore(MemoryStringStore())

    @Test
    fun homeSummary_roundTripsWhileFresh() {
        val summary = HomeSummary(
            practiceDate = "2026-03-20",
            dailyPracticeCount = 1,
            wordOfTheDay = WordOfTheDay("pool", "hello", "merhaba"),
            wotdInMyWords = true,
            recentlyAddedWords = listOf(UserWordCard("w1", "a", "b", categoryName = "Time")),
        )
        store.writeHomeSummary(summary)
        assertEquals(summary, store.readHomeSummary())
    }

    @Test
    fun clearTabCaches_removesHomeSummary() {
        val summary = HomeSummary(
            practiceDate = "2026-03-20",
            dailyPracticeCount = 0,
            wordOfTheDay = WordOfTheDay("pool", "hello", "merhaba"),
            wotdInMyWords = false,
            recentlyAddedWords = emptyList(),
        )
        store.writeHomeSummary(summary)
        store.clearTabCaches()
        assertNull(store.readHomeSummary())
    }
}