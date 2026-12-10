package com.example.wordpracticeapp.data.language

import com.example.wordpracticeapp.data.local.SecureStringStore
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.domain.language.UiLanguage.Companion.fromCode
import com.example.wordpracticeapp.domain.language.UiLanguageRepository

private const val UI_LANGUAGE_KEY = "ui_language"

internal class LocalUiLanguageRepository(
    private val store: SecureStringStore,
) : UiLanguageRepository {
    override suspend fun get(): UiLanguage? = fromCode(store.get(UI_LANGUAGE_KEY))

    override suspend fun save(language: UiLanguage) {
        store.put(UI_LANGUAGE_KEY, language.code)
    }
}