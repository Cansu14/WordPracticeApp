package com.example.wordpracticeapp.presentation.register

import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterConfirmPasswordValidationError
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterEffect
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterEmailValidationError
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterIntent
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterPasswordValidationError
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterReducer
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterState
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterStatus
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterSubmitPhase
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class RegisterReducerTest {
    private val reducer = RegisterReducer()

    private val readyState = RegisterState(
        status = RegisterStatus.Ready(),
    )

    @Test
    fun opened_setsLoadingAndClearsFields() {
        val (next, effect) = reducer.reduce(
            readyState.copy(email = "a", password = "b", confirmPassword = "c"),
            RegisterIntent.Opened,
        )
        assertTrue(next.status is RegisterStatus.Loading)
        assertEquals("", next.email)
        assertEquals("", next.password)
        assertEquals("", next.confirmPassword)
        assertNull(effect)
    }

    @Test
    fun uiLanguageLoaded_setsReadyAndLanguage() {
        val (next, effect) = reducer.reduce(
            RegisterState(status = RegisterStatus.Loading),
            RegisterIntent.UiLanguageLoaded(UiLanguage.Turkish),
        )
        assertTrue(next.status is RegisterStatus.Ready)
        assertEquals(UiLanguage.Turkish, next.uiLanguage)
        assertNull(effect)
    }

    @Test
    fun createAccountClicked_withInvalidInput_setsFieldErrors() {
        val (next, effect) = reducer.reduce(
            readyState.copy(email = "bad", password = "123", confirmPassword = "456"),
            RegisterIntent.CreateAccountClicked,
        )
        val ready = next.status as RegisterStatus.Ready
        assertEquals(RegisterEmailValidationError.BlankOrInvalid, ready.fieldErrors.email)
        assertEquals(RegisterPasswordValidationError.TooShort, ready.fieldErrors.password)
        assertEquals(RegisterConfirmPasswordValidationError.Mismatch, ready.fieldErrors.confirmPassword)
        assertNull(effect)
    }

    @Test
    fun createAccountClicked_withValidInput_setsSubmittingAndSignUpEffect() {
        val (next, effect) = reducer.reduce(
            readyState.copy(
                email = "user@example.com",
                password = "secret",
                confirmPassword = "secret",
            ),
            RegisterIntent.CreateAccountClicked,
        )
        val ready = next.status as RegisterStatus.Ready
        assertEquals(RegisterSubmitPhase.Submitting, ready.submitPhase)
        assertEquals(RegisterEffect.SignUp, effect)
    }
}