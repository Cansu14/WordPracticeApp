package com.example.wordpracticeapp.presentation.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginFieldErrors
import com.example.wordpracticeapp.testing.WordPracticeUiTest
import org.junit.Test

class LoginUiTest : WordPracticeUiTest() {
    private val strings = uiStrings(UiLanguage.English)

    @Test
    fun showsWelcomeTitleAndLogInButton() {
        setWordPracticeContent {
            LoginContent(
                uiLanguage = UiLanguage.English,
                email = "",
                password = "",
                showPassword = false,
                fieldErrors = LoginFieldErrors.None,
                formError = null,
                isFormEnabled = true,
                isSubmitting = false,
                onEmailChanged = {},
                onPasswordChanged = {},
                onShowPasswordToggled = {},
                onLogInClicked = {},
                onCreateAccountClicked = {},
            )
        }

        composeRule.onNode(staticText(strings.loginTitle)).assertIsDisplayed()
        composeRule.onNode(button(strings.loginButtonLabel)).assertIsDisplayed()
        composeRule.onNode(button(strings.loginCreateAccountLabel)).assertIsDisplayed()
    }

    @Test
    fun emptySubmitShowsFieldErrors() {
        var fieldErrors by mutableStateOf(LoginFieldErrors.None)
        setWordPracticeContent {
            LoginContent(
                uiLanguage = UiLanguage.English,
                email = "",
                password = "",
                showPassword = false,
                fieldErrors = fieldErrors,
                formError = null,
                isFormEnabled = true,
                isSubmitting = false,
                onEmailChanged = {},
                onPasswordChanged = {},
                onShowPasswordToggled = {},
                onLogInClicked = {
                    fieldErrors = LoginFieldErrors(
                        email = com.example.wordpracticeapp.presentation.login.viewmodel.LoginEmailValidationError.Blank,
                        password = com.example.wordpracticeapp.presentation.login.viewmodel.LoginPasswordValidationError.Blank,
                    )
                },
                onCreateAccountClicked = {},
            )
        }

        composeRule.onNode(button(strings.loginButtonLabel)).performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithText(strings.loginEmptyEmailError).assertIsDisplayed()
        composeRule.onNodeWithText(strings.loginEmptyPasswordError).assertIsDisplayed()
    }
}
