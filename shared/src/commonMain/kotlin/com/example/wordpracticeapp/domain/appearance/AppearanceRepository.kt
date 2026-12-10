package com.example.wordpracticeapp.domain.appearance

interface AppearanceRepository {
    suspend fun get(): AppearanceMode?
    suspend fun save(mode: AppearanceMode)
}