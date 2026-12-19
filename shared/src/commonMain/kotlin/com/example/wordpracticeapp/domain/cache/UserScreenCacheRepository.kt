package com.example.wordpracticeapp.domain.cache

interface UserScreenCacheRepository {
    suspend fun clearTabCaches()
}