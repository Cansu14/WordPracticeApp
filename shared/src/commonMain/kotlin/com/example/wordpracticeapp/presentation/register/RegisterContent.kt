package com.example.wordpracticeapp.presentation.register

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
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
import com.example.wordpracticeapp.presentation.i18n.confirmPasswordErrorText
import com.example.wordpracticeapp.presentation.i18n.emailErrorText
import com.example.wordpracticeapp.presentation.i18n.passwordErrorText
import com.example.wordpracticeapp.presentation.i18n.toRegisterDisplay
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.login.LoginScaffold
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterConfirmPasswordValidationError
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterEmailValidationError
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterFieldErrors
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterPasswordValidationError
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun RegisterContent(
    uiLanguage: UiLanguage,
    email: String,
    password: String,
    confirmPassword: String,
    showPassword: Boolean,
    fieldErrors: RegisterFieldErrors,
    formError: AuthError?,
    showEmailConfirmation: Boolean,
    isFormEnabled: Boolean,
    isCreateAccountEnabled: Boolean,
    isSubmitting: Boolean,
    onEmailChanged: (String) -> Unit,
    onPasswordChanged: (String) -> Unit,
    onConfirmPasswordChanged: (String) -> Unit,
    onShowPasswordToggled: () -> Unit,
    onCreateAccountClicked: () -> Unit,
    onLogInClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = uiStrings(uiLanguage)
    val colors = WordPracticeTheme.colors
    val authDisplay = formError?.toRegisterDisplay(strings)
    val emailFieldError = fieldErrors.emailErrorText(strings) ?: authDisplay?.emailError
    val passwordFieldError = fieldErrors.passwordErrorText(strings) ?: authDisplay?.passwordError

    LoginScaffold(modifier) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(
                    top = WordPracticeDimens.loginHeaderTop,
                    start = WordPracticeDimens.screenHorizontal,
                    end = WordPracticeDimens.screenHorizontal,
                ),
        ) {
            Text(
                text = strings.registerTitle,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                style = WordPracticeTypography.loginTitle,
            )
            Text(
                text = strings.registerSubtitle,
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
                    label = strings.registerEmailLabel,
                    placeholder = strings.registerEmailPlaceholder,
                    enabled = isFormEnabled,
                    isError = emailFieldError != null,
                    errorMessage = emailFieldError,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    leadingIcon = { tint -> WordPracticeEmailIcon(tint = tint) },
                )
                WordPracticeIconTextField(
                    value = password,
                    onValueChange = onPasswordChanged,
                    label = strings.registerPasswordLabel,
                    placeholder = strings.registerPasswordPlaceholder,
                    enabled = isFormEnabled,
                    isError = passwordFieldError != null,
                    errorMessage = passwordFieldError,
                    helperText = if (passwordFieldError == null) strings.registerPasswordHint else null,
                    passwordHidden = !showPassword,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    leadingIcon = { tint -> WordPracticeLockIcon(tint = tint) },
                    trailingContent = {
                        PasswordVisibilityToggle(
                            enabled = isFormEnabled,
                            contentDescription = strings.registerShowPasswordLabel,
                            onClick = onShowPasswordToggled,
                        )
                    },
                )
                WordPracticeIconTextField(
                    value = confirmPassword,
                    onValueChange = onConfirmPasswordChanged,
                    label = strings.registerConfirmPasswordLabel,
                    placeholder = strings.registerConfirmPasswordPlaceholder,
                    enabled = isFormEnabled,
                    isError = fieldErrors.confirmPasswordErrorText(strings) != null,
                    errorMessage = fieldErrors.confirmPasswordErrorText(strings),
                    passwordHidden = !showPassword,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    leadingIcon = { tint -> WordPracticeLockIcon(tint = tint) },
                    trailingContent = {
                        PasswordVisibilityToggle(
                            enabled = isFormEnabled,
                            contentDescription = strings.registerShowPasswordLabel,
                            onClick = onShowPasswordToggled,
                        )
                    },
                )
                if (showEmailConfirmation) {
                    Text(
                        text = strings.registerCheckEmailMessage,
                        modifier = Modifier.fillMaxWidth(),
                        style = WordPracticeTypography.fieldHint,
                    )
                }
                authDisplay?.formError?.let { message ->
                    Text(
                        text = message,
                        modifier = Modifier.fillMaxWidth(),
                        style = WordPracticeTypography.fieldLabel,
                        color = colors.favorite,
                    )
                }
                WordPracticeButterButton(
                    text = strings.registerButtonLabel,
                    onClick = onCreateAccountClicked,
                    enabled = isCreateAccountEnabled,
                    loading = isSubmitting,
                    modifier = Modifier.padding(top = WordPracticeDimens.registerSubmitTop),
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
                text = strings.registerAltPrompt,
                style = WordPracticeTypography.loginFooterPrompt,
            )
            Box(
                modifier = Modifier
                    .heightIn(min = WordPracticeDimens.touchMin)
                    .clickable(
                        enabled = isFormEnabled,
                        role = Role.Button,
                        onClick = onLogInClicked,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = strings.registerLogInLabel,
                    style = WordPracticeTypography.loginFooterLink,
                )
            }
        }
    }
}

@Composable
private fun PasswordVisibilityToggle(
    enabled: Boolean,
    contentDescription: String,
    onClick: () -> Unit,
) {
    val colors = WordPracticeTheme.colors
    Box(
        modifier = Modifier
            .padding(end = WordPracticeDimens.loginEyeIconEndInset)
            .heightIn(min = WordPracticeDimens.touchMin)
            .semantics { this.contentDescription = contentDescription }
            .clickable(
                enabled = enabled,
                role = Role.Button,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        WordPracticeEyeIcon(tint = colors.text2)
    }
}

@Preview(
    name = "Register form — light",
    widthDp = REGISTER_PREVIEW_WIDTH_DP,
    heightDp = REGISTER_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun RegisterContentPreviewLight() {
    RegisterPreviewTheme(dark = false) { RegisterContentFormPreview() }
}

@Preview(
    name = "Register form — dark",
    widthDp = REGISTER_PREVIEW_WIDTH_DP,
    heightDp = REGISTER_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun RegisterContentPreviewDark() {
    RegisterPreviewTheme(dark = true) { RegisterContentFormPreview() }
}

@Composable
private fun RegisterContentFormPreview() {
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

@Composable
private fun RegisterContentSubmittingPreviewBody() {
    RegisterContent(
        uiLanguage = UiLanguage.Turkish,
        email = "you@example.com",
        password = "secret",
        confirmPassword = "secret",
        showPassword = false,
        fieldErrors = RegisterFieldErrors.None,
        formError = null,
        showEmailConfirmation = false,
        isFormEnabled = false,
        isCreateAccountEnabled = false,
        isSubmitting = true,
        onEmailChanged = {},
        onPasswordChanged = {},
        onConfirmPasswordChanged = {},
        onShowPasswordToggled = {},
        onCreateAccountClicked = {},
        onLogInClicked = {},
    )
}

@Preview(
    name = "Register submitting — light",
    widthDp = REGISTER_PREVIEW_WIDTH_DP,
    heightDp = REGISTER_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun RegisterContentSubmittingPreviewLight() {
    RegisterPreviewTheme(dark = false) { RegisterContentSubmittingPreviewBody() }
}

@Preview(
    name = "Register submitting — dark",
    widthDp = REGISTER_PREVIEW_WIDTH_DP,
    heightDp = REGISTER_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun RegisterContentSubmittingPreviewDark() {
    RegisterPreviewTheme(dark = true) { RegisterContentSubmittingPreviewBody() }
}