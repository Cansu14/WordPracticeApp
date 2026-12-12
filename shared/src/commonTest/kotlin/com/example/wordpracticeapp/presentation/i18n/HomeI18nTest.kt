package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.home.HomeLoadError
import com.example.wordpracticeapp.domain.language.UiLanguage
import kotlin.test.Test
import kotlin.test.assertEquals

class HomeI18nTest {
    @Test
    fun english_homeLoadErrors() {
        val strings = uiStrings(UiLanguage.English)
        assertEquals(
            strings.homeLoadErrorNetwork,
            strings.homeLoadErrorMessage(HomeLoadError.Network),
        )
        assertEquals(
            strings.homeLoadErrorUnknown,
            strings.homeLoadErrorMessage(HomeLoadError.Unknown()),
        )
    }
}