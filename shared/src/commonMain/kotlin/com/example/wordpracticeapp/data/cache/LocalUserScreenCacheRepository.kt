package com.example.wordpracticeapp.data.cache

import com.example.wordpracticeapp.domain.cache.UserScreenCacheRepository

internal class LocalUserScreenCacheRepository(
    private val store: ScreenDataCacheStore,
) : UserScreenCacheRepository {
    override suspend fun clearTabCaches() {
        store.clearTabCaches()
    }
}