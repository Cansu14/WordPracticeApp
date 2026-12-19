package com.example.wordpracticeapp.data.cache

import com.example.wordpracticeapp.data.local.SecureStringStore
import com.example.wordpracticeapp.domain.home.HomeSummary
import com.example.wordpracticeapp.domain.profile.ProfileSummary
import com.example.wordpracticeapp.domain.words.LibraryCategory
import com.example.wordpracticeapp.domain.words.WordsLibrary

internal class ScreenDataCacheStore(
    store: SecureStringStore,
) {
    private val jsonCache = TimedLocalJsonCache(store)

    fun readHomeSummary(): HomeSummary? =
        jsonCache.readFresh<CachedHomeSummary>(KEY_HOME_SUMMARY, SCREEN_DATA_CACHE_TTL_MILLIS)?.toDomain()

    fun writeHomeSummary(summary: HomeSummary) {
        jsonCache.write(KEY_HOME_SUMMARY, summary.toCachePayload())
    }

    fun readWordsLibrary(): WordsLibrary? =
        jsonCache.readFresh<CachedWordsLibrary>(KEY_WORDS_LIBRARY, SCREEN_DATA_CACHE_TTL_MILLIS)?.toDomain()

    fun writeWordsLibrary(library: WordsLibrary) {
        jsonCache.write(KEY_WORDS_LIBRARY, library.toCachePayload())
        jsonCache.write(KEY_LIBRARY_CATEGORIES, library.categories.toCachePayload())
    }

    fun readLibraryCategories(): List<LibraryCategory>? =
        jsonCache.readFresh<List<CachedLibraryCategory>>(
            KEY_LIBRARY_CATEGORIES,
            SCREEN_DATA_CACHE_TTL_MILLIS,
        )?.toDomainCategories()

    fun writeLibraryCategories(categories: List<LibraryCategory>) {
        jsonCache.write(KEY_LIBRARY_CATEGORIES, categories.toCachePayload())
    }

    fun readProfileSummary(): ProfileSummary? =
        jsonCache.readFresh<CachedProfileSummary>(KEY_PROFILE_SUMMARY, SCREEN_DATA_CACHE_TTL_MILLIS)?.toDomain()

    fun writeProfileSummary(summary: ProfileSummary) {
        jsonCache.write(KEY_PROFILE_SUMMARY, summary.toCachePayload())
    }

    fun clearTabCaches() {
        jsonCache.removeAll(
            listOf(
                KEY_HOME_SUMMARY,
                KEY_WORDS_LIBRARY,
                KEY_LIBRARY_CATEGORIES,
                KEY_PROFILE_SUMMARY,
            ),
        )
    }

    companion object {
        private const val KEY_HOME_SUMMARY = "screen_cache_home_summary"
        private const val KEY_WORDS_LIBRARY = "screen_cache_words_library"
        private const val KEY_LIBRARY_CATEGORIES = "screen_cache_library_categories"
        private const val KEY_PROFILE_SUMMARY = "screen_cache_profile_summary"
    }
}