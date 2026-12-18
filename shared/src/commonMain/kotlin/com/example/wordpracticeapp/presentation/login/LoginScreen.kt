package com.example.wordpracticeapp.presentation.login

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginEffect
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginIntent
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginStatus
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginSubmitPhase
import com.example.wordpracticeapp.presentation.login.viewmodel.LoginViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onNavigateToHome: () -> Unit = {},
    onNavigateToCreateAccount: () -> Unit = {},
    onNavigateToForgotPassword: () -> Unit = {},
) {
    val viewModel: LoginViewModel = koinViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle(context = Dispatchers.Main.immediate)

    LaunchedEffect(Unit) {
        viewModel.sendIntent(LoginIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                LoginEffect.NavigateToHome -> onNavigateToHome()
                LoginEffect.NavigateToRegister -> onNavigateToCreateAccount()
                LoginEffect.NavigateToForgotPassword -> onNavigateToForgotPassword()
                LoginEffect.SignIn -> Unit
            }
        }
    }

    when (val status = state.status) {
        LoginStatus.Loading -> LoginLoading(
            uiLanguage = state.uiLanguage,
            modifier = modifier,
        )

        is LoginStatus.Ready -> LoginContent(
            uiLanguage = state.uiLanguage,
            email = state.email,
            password = state.password,
            showPassword = state.showPassword,
            fieldErrors = status.fieldErrors,
            formError = status.formError,
            isFormEnabled = status.submitPhase != LoginSubmitPhase.Submitting,
            isSubmitting = status.submitPhase == LoginSubmitPhase.Submitting,
            onEmailChanged = { viewModel.sendIntent(LoginIntent.EmailChanged(it)) },
            onPasswordChanged = { viewModel.sendIntent(LoginIntent.PasswordChanged(it)) },
            onShowPasswordToggled = { viewModel.sendIntent(LoginIntent.ShowPasswordToggled) },
            onLogInClicked = { viewModel.sendIntent(LoginIntent.LogInClicked) },
            onCreateAccountClicked = { viewModel.sendIntent(LoginIntent.CreateAccountClicked) },
            modifier = modifier,
        )
    }
}