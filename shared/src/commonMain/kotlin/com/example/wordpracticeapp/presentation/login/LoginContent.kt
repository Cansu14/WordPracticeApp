package com.example.wordpracticeapp.presentation.login

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.auth.AuthError
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeEmailIcon
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeEyeIcon
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeIconTextField
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeLockIcon
import com.example.wordpracticeapp.presentation.i18n.emailErrorText
import com.example.wordpracticeapp.presentation.i18n.passwordErrorText
import com.example.wordpracticeapp.presentation.i18n.toLoginDisplay
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginEmailValidationError
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginFieldErrors
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginPasswordValidationError
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun LoginContent(
    uiLanguage: UiLanguage,
    email: String,
    password: String,
    showPassword: Boolean,
    fieldErrors: LoginFieldErrors,
    formError: AuthError?,
    isFormEnabled: Boolean,
    isSubmitting: Boolean,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onShowPasswordToggled: () -> Unit,
    onLogInClicked: () -> Unit,
    onCreateAccountClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = uiStrings(uiLanguage)
    val colors = WordPracticeTheme.colors
    val authDisplay = formError?.toLoginDisplay(strings)
    val emailFieldError = fieldErrors.emailErrorText(strings) ?: authDisplay?.emailError
    val passwordFieldError = fieldErrors.passwordErrorText(strings) ?: authDisplay?.passwordError

    LoginScaffold(modifier) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(
                    top = WordPracticeDimens.loginHeaderTop,
                    start = WordPracticeDimens.screenHorizontal,
                    end = WordPracticeDimens.screenHorizontal,
                ),
        ) {
            Text(
                text = strings.loginTitle,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                style = WordPracticeTypography.loginTitle,
            )
            Text(
                text = strings.loginSubtitle,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = WordPracticeDimens.loginTitleSubtitleGap),
                textAlign = TextAlign.Center,
                style = WordPracticeTypography.loginSubtitle,
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = WordPracticeDimens.loginFormTop),
                verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space4),
            ) {
                WordPracticeIconTextField(
                    value = email,
                    onValueChange = onEmailChanged,
                    label = strings.loginEmailLabel,
                    placeholder = strings.loginEmailPlaceholder,
                    enabled = isFormEnabled,
                    isError = emailFieldError != null,
                    errorMessage = emailFieldError,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    leadingIcon = { tint -> WordPracticeEmailIcon(tint = tint) },
                )
                WordPracticeIconTextField(
                    value = password,
                    onValueChange = onPasswordChanged,
                    label = strings.loginPasswordLabel,
                    placeholder = strings.loginPasswordPlaceholder,
                    enabled = isFormEnabled,
                    isError = passwordFieldError != null,
                    errorMessage = passwordFieldError,
                    passwordHidden = !showPassword,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    leadingIcon = { tint -> WordPracticeLockIcon(tint = tint) },
                    trailingContent = {
                        Box(
                            modifier = Modifier
                                .padding(end = WordPracticeDimens.loginEyeIconEndInset)
                                .heightIn(min = WordPracticeDimens.touchMin)
                                .semantics { contentDescription = strings.loginShowPasswordLabel }
                                .clickable(
                                    enabled = isFormEnabled,
                                    role = Role.Button,
                                    onClick = onShowPasswordToggled,
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            WordPracticeEyeIcon(tint = colors.text2)
                        }
                    },
                )
                authDisplay?.formError?.let { message ->
                    Text(
                        text = message,
                        modifier = Modifier.fillMaxWidth(),
                        style = WordPracticeTypography.fieldLabel,
                        color = colors.favorite,
                    )
                }
                WordPracticeButterButton(
                    text = strings.loginButtonLabel,
                    onClick = onLogInClicked,
                    enabled = isFormEnabled,
                    loading = isSubmitting,
                    modifier = Modifier.padding(top = WordPracticeDimens.loginSubmitTop),
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(
                    start = WordPracticeDimens.screenHorizontal,
                    end = WordPracticeDimens.screenHorizontal,
                    bottom = WordPracticeDimens.loginFooterBottom,
                )
                .heightIn(min = WordPracticeDimens.touchMin),
            horizontalArrangement = Arrangement.spacedBy(
                WordPracticeDimens.loginFooterPromptLinkGap,
                Alignment.CenterHorizontally,
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = strings.loginAltPrompt,
                style = WordPracticeTypography.loginFooterPrompt,
            )
            Box(
                modifier = Modifier
                    .heightIn(min = WordPracticeDimens.touchMin)
                    .clickable(
                        enabled = isFormEnabled,
                        role = Role.Button,
                        onClick = onCreateAccountClicked,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = strings.loginCreateAccountLabel,
                    style = WordPracticeTypography.loginFooterLink,
                )
            }
        }
    }
}

@Composable
private fun LoginContentFormPreview() {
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

@Composable
private fun LoginContentSubmittingPreviewBody() {
    LoginContent(
        uiLanguage = UiLanguage.Turkish,
        email = "you@example.com",
        password = "secret",
        showPassword = false,
        fieldErrors = LoginFieldErrors.None,
        formError = null,
        isFormEnabled = false,
        isSubmitting = true,
        onEmailChanged = {},
        onPasswordChanged = {},
        onShowPasswordToggled = {},
        onLogInClicked = {},
        onCreateAccountClicked = {},
    )
}

@Composable
private fun LoginContentValidationPreviewBody() {
    LoginContent(
        uiLanguage = UiLanguage.English,
        email = "",
        password = "",
        showPassword = true,
        fieldErrors = LoginFieldErrors(
            email = LoginEmailValidationError.Blank,
            password = LoginPasswordValidationError.Blank,
        ),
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

@Composable
private fun LoginContentAuthErrorPreviewBody() {
    LoginContent(
        uiLanguage = UiLanguage.English,
        email = "you@example.com",
        password = "wrong",
        showPassword = false,
        fieldErrors = LoginFieldErrors.None,
        formError = AuthError.InvalidCredentials(),
        isFormEnabled = true,
        isSubmitting = false,
        onEmailChanged = {},
        onPasswordChanged = {},
        onShowPasswordToggled = {},
        onLogInClicked = {},
        onCreateAccountClicked = {},
    )
}

@Preview(
    name = "Login form — light",
    widthDp = LOGIN_PREVIEW_WIDTH_DP,
    heightDp = LOGIN_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun LoginContentPreviewLight() {
    LoginPreviewTheme(dark = false) { LoginContentFormPreview() }
}

@Preview(
    name = "Login form — dark",
    widthDp = LOGIN_PREVIEW_WIDTH_DP,
    heightDp = LOGIN_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun LoginContentPreviewDark() {
    LoginPreviewTheme(dark = true) { LoginContentFormPreview() }
}

@Preview(
    name = "Login submitting — light",
    widthDp = LOGIN_PREVIEW_WIDTH_DP,
    heightDp = LOGIN_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun LoginContentSubmittingPreviewLight() {
    LoginPreviewTheme(dark = false) { LoginContentSubmittingPreviewBody() }
}

@Preview(
    name = "Login submitting — dark",
    widthDp = LOGIN_PREVIEW_WIDTH_DP,
    heightDp = LOGIN_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun LoginContentSubmittingPreviewDark() {
    LoginPreviewTheme(dark = true) { LoginContentSubmittingPreviewBody() }
}

@Preview(
    name = "Login validation — light",
    widthDp = LOGIN_PREVIEW_WIDTH_DP,
    heightDp = LOGIN_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun LoginContentValidationPreviewLight() {
    LoginPreviewTheme(dark = false) { LoginContentValidationPreviewBody() }
}

@Preview(
    name = "Login validation — dark",
    widthDp = LOGIN_PREVIEW_WIDTH_DP,
    heightDp = LOGIN_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun LoginContentValidationPreviewDark() {
    LoginPreviewTheme(dark = true) { LoginContentValidationPreviewBody() }
}

@Preview(
    name = "Login auth error — light",
    widthDp = LOGIN_PREVIEW_WIDTH_DP,
    heightDp = LOGIN_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun LoginContentAuthErrorPreviewLight() {
    LoginPreviewTheme(dark = false) { LoginContentAuthErrorPreviewBody() }
}

@Preview(
    name = "Login auth error — dark",
    widthDp = LOGIN_PREVIEW_WIDTH_DP,
    heightDp = LOGIN_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun LoginContentAuthErrorPreviewDark() {
    LoginPreviewTheme(dark = true) { LoginContentAuthErrorPreviewBody() }
}