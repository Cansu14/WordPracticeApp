package com.example.wordpracticeapp.presentation.register

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterConfirmPasswordValidationError
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterEmailValidationError
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterFieldErrors
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterPasswordValidationError
import com.example.wordpracticeapp.testing.WordPracticeUiTest
import org.junit.Test

class RegisterUiTest : WordPracticeUiTest() {
    private val strings = uiStrings(UiLanguage.English)

    @Test
    fun showsTitleAndCreateAccountButton() {
        setWordPracticeContent {
            RegisterContent(
                uiLanguage = UiLanguage.English,
                email = "",
                password = "",
                confirmPassword = "",
                showPassword = false,
                fieldErrors = RegisterFieldErrors.None,
                formError = null,
                showEmailConfirmation = false,
                isFormEnabled = true,
                isCreateAccountEnabled = true,
                isSubmitting = false,
                onEmailChanged = {},
                onPasswordChanged = {},
                onConfirmPasswordChanged = {},
                onShowPasswordToggled = {},
                onCreateAccountClicked = {},
                onLogInClicked = {},
            )
        }

        composeRule.onNode(staticText(strings.registerTitle)).assertIsDisplayed()
        composeRule.onNode(button(strings.registerButtonLabel)).assertIsDisplayed()
        composeRule.onNode(button(strings.registerLogInLabel)).assertIsDisplayed()
    }

    @Test
    fun invalidSubmitShowsFieldErrors() {
        var fieldErrors by mutableStateOf(RegisterFieldErrors.None)
        setWordPracticeContent {
            RegisterContent(
                uiLanguage = UiLanguage.English,
                email = "bad",
                password = "123",
                confirmPassword = "456",
                showPassword = false,
                fieldErrors = fieldErrors,
                formError = null,
                showEmailConfirmation = false,
                isFormEnabled = true,
                isCreateAccountEnabled = true,
                isSubmitting = false,
                onEmailChanged = {},
                onPasswordChanged = {},
                onConfirmPasswordChanged = {},
                onShowPasswordToggled = {},
                onCreateAccountClicked = {
                    fieldErrors = RegisterFieldErrors(
                        email = RegisterEmailValidationError.BlankOrInvalid,
                        password = RegisterPasswordValidationError.TooShort,
                        confirmPassword = RegisterConfirmPasswordValidationError.Mismatch,
                    )
                },
                onLogInClicked = {},
            )
        }

        composeRule.onNode(button(strings.registerButtonLabel)).performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText(strings.registerInvalidEmailError).assertIsDisplayed()
        composeRule.onNodeWithText(strings.registerPasswordTooShortError).assertIsDisplayed()
        composeRule.onNodeWithText(strings.registerPasswordsMismatchError).assertIsDisplayed()
    }
}
