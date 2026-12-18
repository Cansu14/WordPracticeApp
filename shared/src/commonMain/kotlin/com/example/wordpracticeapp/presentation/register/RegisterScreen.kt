package com.example.wordpracticeapp.presentation.register

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterEffect
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterIntent
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterStatus
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterSubmitPhase
import com.example.wordpracticeapp.presentation.register.viewmodel.RegisterViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun RegisterScreen(
    modifier: Modifier = Modifier,
    onNavigateToHome: () -> Unit = {},
    onNavigateToLogin: () -> Unit = {},
) {
    val viewModel: RegisterViewModel = koinViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle(context = Dispatchers.Main.immediate)

    LaunchedEffect(Unit) {
        viewModel.sendIntent(RegisterIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                RegisterEffect.NavigateToHome -> onNavigateToHome()
                RegisterEffect.NavigateToLogin -> onNavigateToLogin()
                RegisterEffect.SignUp -> Unit
            }
        }
    }

    when (val status = state.status) {
        RegisterStatus.Loading -> RegisterLoading(
            uiLanguage = state.uiLanguage,
            modifier = modifier,
        )

        is RegisterStatus.Ready -> {
            val isSubmitting = status.submitPhase == RegisterSubmitPhase.Submitting
            val isFormEnabled = !isSubmitting
            RegisterContent(
                uiLanguage = state.uiLanguage,
                email = state.email,
                password = state.password,
                confirmPassword = state.confirmPassword,
                showPassword = state.showPassword,
                fieldErrors = status.fieldErrors,
                formError = status.formError,
                showEmailConfirmation = status.showEmailConfirmation,
                isFormEnabled = isFormEnabled,
                isCreateAccountEnabled = isFormEnabled && !status.showEmailConfirmation,
                isSubmitting = isSubmitting,
                onEmailChanged = { viewModel.sendIntent(RegisterIntent.EmailChanged(it)) },
                onPasswordChanged = { viewModel.sendIntent(RegisterIntent.PasswordChanged(it)) },
                onConfirmPasswordChanged = {
                    viewModel.sendIntent(RegisterIntent.ConfirmPasswordChanged(it))
                },
                onShowPasswordToggled = { viewModel.sendIntent(RegisterIntent.ShowPasswordToggled) },
                onCreateAccountClicked = { viewModel.sendIntent(RegisterIntent.CreateAccountClicked) },
                onLogInClicked = { viewModel.sendIntent(RegisterIntent.LogInClicked) },
                modifier = modifier,
            )
        }
    }
}