package com.example.wordpracticeapp.domain.language

import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import kotlin.test.Test
import kotlin.test.assertEquals

class GetUiLanguageUseCaseImplTest {
    @Test
    fun returnsSavedLanguageWhenPresent() = runTest {
        val repository = FakeUiLanguageRepository(saved = UiLanguage.Turkish)
        val useCase = GetUiLanguageUseCaseImpl(repository)

        assertEquals(UiLanguage.Turkish, useCase(Unit).first())
    }

    @Test
    fun fallsBackToDefaultForDeviceWhenMissing() = runTest {
        val repository = FakeUiLanguageRepository(saved = null)
        val useCase = GetUiLanguageUseCaseImpl(repository)

        assertEquals(
            DefaultUiLanguage.forDeviceLocale("en"),
            useCase(Unit).first(),
        )
    }

    private class FakeUiLanguageRepository(
        private val saved: UiLanguage?,
    ) : UiLanguageRepository {
        override suspend fun get(): UiLanguage? = saved

        override suspend fun save(language: UiLanguage) = Unit
    }
}