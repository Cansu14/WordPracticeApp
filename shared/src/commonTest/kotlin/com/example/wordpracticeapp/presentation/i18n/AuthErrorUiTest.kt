package com.example.wordpracticeapp.presentation.i18n

import com.example.wordpracticeapp.domain.auth.AuthError
import com.example.wordpracticeapp.domain.language.UiLanguage
import kotlin.test.Test
import kotlin.test.assertEquals

class AuthErrorUiTest {
    private val strings = uiStrings(UiLanguage.Turkish)

    @Test
    fun registerRateLimited_showsRateLimitCopy() {
        val display = AuthError.RateLimited().toRegisterDisplay(strings)
        assertEquals(strings.registerErrorRateLimited, display.formError)
    }

    @Test
    fun loginRateLimited_showsRateLimitCopy() {
        val display = AuthError.RateLimited().toLoginDisplay(strings)
        assertEquals(strings.loginErrorRateLimited, display.formError)
    }

    @Test
    fun registerNetwork_stillShowsNetworkCopy() {
        val display = AuthError.Network().toRegisterDisplay(strings)
        assertEquals(strings.registerErrorNetwork, display.formError)
    }

    @Test
    fun loginEmailNotConfirmed_showsConfirmCopy() {
        val display = AuthError.EmailNotConfirmed().toLoginDisplay(strings)
        assertEquals(strings.loginErrorEmailNotConfirmed, display.formError)
    }
}
