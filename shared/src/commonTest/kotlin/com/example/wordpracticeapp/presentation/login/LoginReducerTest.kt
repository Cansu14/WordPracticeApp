package com.example.wordpracticeapp.presentation.login

import com.example.wordpracticeapp.domain.auth.AuthError
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginEffect
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginEmailValidationError
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginFieldErrors
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginIntent
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginPasswordValidationError
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginReducer
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginState
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginStatus
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginSubmitPhase
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class LoginReducerTest {
    private val reducer = LoginReducer()

    private val readyState = LoginState(
        status = LoginStatus.Ready(),
        uiLanguage = UiLanguage.English,
    )

    @Test
    fun opened_setsLoadingAndClearsFields() {
        val (next, effect) = reducer.reduce(
            readyState.copy(email = "a", password = "b"),
            LoginIntent.Opened,
        )
        assertEquals(LoginStatus.Loading, next.status)
        assertEquals("", next.email)
        assertEquals("", next.password)
        assertNull(effect)
    }

    @Test
    fun uiLanguageLoaded_setsReady() {
        val (next, effect) = reducer.reduce(
            LoginState(status = LoginStatus.Loading),
            LoginIntent.UiLanguageLoaded(UiLanguage.Turkish),
        )
        assertTrue(next.status is LoginStatus.Ready)
        assertEquals(UiLanguage.Turkish, next.uiLanguage)
        assertNull(effect)
    }

    @Test
    fun logInClicked_withEmptyFields_setsFieldErrors() {
        val (next, effect) = reducer.reduce(readyState, LoginIntent.LogInClicked)
        val ready = next.status as LoginStatus.Ready
        assertEquals(LoginEmailValidationError.Blank, ready.fieldErrors.email)
        assertEquals(LoginPasswordValidationError.Blank, ready.fieldErrors.password)
        assertEquals(LoginSubmitPhase.Idle, ready.submitPhase)
        assertNull(effect)
    }

    @Test
    fun logInClicked_withInvalidEmail_setsEmailError() {
        val (next, effect) = reducer.reduce(
            readyState.copy(email = "not-an-email", password = "secret12"),
            LoginIntent.LogInClicked,
        )
        val ready = next.status as LoginStatus.Ready
        assertEquals(LoginEmailValidationError.Invalid, ready.fieldErrors.email)
        assertNull(ready.fieldErrors.password)
        assertNull(effect)
    }

    @Test
    fun logInClicked_withShortPassword_setsPasswordError() {
        val (next, effect) = reducer.reduce(
            readyState.copy(email = "a@b.co", password = "12345"),
            LoginIntent.LogInClicked,
        )
        val ready = next.status as LoginStatus.Ready
        assertNull(ready.fieldErrors.email)
        assertEquals(LoginPasswordValidationError.TooShort, ready.fieldErrors.password)
        assertNull(effect)
    }

    @Test
    fun logInClicked_withCredentials_setsSubmittingAndSignInEffect() {
        val (next, effect) = reducer.reduce(
            readyState.copy(email = "a@b.co", password = "secret"),
            LoginIntent.LogInClicked,
        )
        val ready = next.status as LoginStatus.Ready
        assertEquals(LoginSubmitPhase.Submitting, ready.submitPhase)
        assertEquals(LoginEffect.SignIn, effect)
    }

    @Test
    fun signInSucceeded_navigatesHome() {
        val (next, effect) = reducer.reduce(
            readyState.copy(status = LoginStatus.Ready(submitPhase = LoginSubmitPhase.Submitting)),
            LoginIntent.SignInSucceeded,
        )
        assertTrue(next.status is LoginStatus.Ready)
        assertEquals(LoginEffect.NavigateToHome, effect)
    }

    @Test
    fun signInFailed_storesAuthError() {
        val (next, effect) = reducer.reduce(
            readyState.copy(status = LoginStatus.Ready(submitPhase = LoginSubmitPhase.Submitting)),
            LoginIntent.SignInFailed(AuthError.Network()),
        )
        val ready = next.status as LoginStatus.Ready
        assertEquals(LoginSubmitPhase.Failed, ready.submitPhase)
        assertTrue(ready.formError is AuthError.Network)
        assertNull(effect)
    }
}