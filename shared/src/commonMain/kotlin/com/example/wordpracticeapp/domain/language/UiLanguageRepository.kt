package com.example.wordpracticeapp.domain.language

interface UiLanguageRepository {
    suspend fun get(): UiLanguage?

    suspend fun save(language: UiLanguage)
}