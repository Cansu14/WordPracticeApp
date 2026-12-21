package com.example.wordpracticeapp.data.home

import com.example.wordpracticeapp.data.cache.ScreenDataCacheStore
import com.example.wordpracticeapp.domain.home.HomeRepository
import com.example.wordpracticeapp.domain.home.HomeSummary
import com.example.wordpracticeapp.domain.home.WordOfTheDay

internal class CachingHomeRepository(
    private val delegate: SupabaseHomeRepository,
    private val cache: ScreenDataCacheStore,
) : HomeRepository {
    override suspend fun getHomeSummary(forceRefresh: Boolean): HomeSummary {
        if (!forceRefresh) {
            cache.readHomeSummary()?.let { return it }
        }
        val remote = delegate.getHomeSummary()
        cache.writeHomeSummary(remote)
        return remote
    }

    override suspend fun ensureDemoPreviewData() {
        delegate.ensureDemoPreviewData()
    }

    override suspend fun getWordOfTheDay(practiceDate: String): WordOfTheDay =
        delegate.getWordOfTheDay(practiceDate)

    override suspend fun addTodayWotdToMyWords() {
        delegate.addTodayWotdToMyWords()
        cache.clearTabCaches()
    }

    override suspend fun removeTodayWotdFromMyWords() {
        delegate.removeTodayWotdFromMyWords()
        cache.clearTabCaches()
    }

    override suspend fun deleteUserWord(wordId: String) {
        delegate.deleteUserWord(wordId)
        cache.clearTabCaches()
    }
}