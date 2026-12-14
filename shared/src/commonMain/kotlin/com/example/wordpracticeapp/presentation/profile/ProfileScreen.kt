package com.example.wordpracticeapp.presentation.profile

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.profile.composable.ProfileLogOutConfirmDialog
import com.example.wordpracticeapp.presentation.profile.viewmodel.ProfileEffect
import com.example.wordpracticeapp.presentation.profile.viewmodel.ProfileIntent
import com.example.wordpracticeapp.presentation.profile.viewmodel.ProfileStatus
import com.example.wordpracticeapp.presentation.profile.viewmodel.ProfileViewModel
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    viewModel: ProfileViewModel = koinViewModel(),
    onNavigateToHome: () -> Unit = {},
    onNavigateToWords: () -> Unit = {},
    onNavigateToPractice: () -> Unit = {},
    onUiLanguageChanged: (com.example.wordpracticeapp.domain.language.UiLanguage) -> Unit = {},
    onSignedOut: () -> Unit = {},
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.sendIntent(ProfileIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                ProfileEffect.NavigateToHome -> onNavigateToHome()
                ProfileEffect.NavigateToWords -> onNavigateToWords()
                ProfileEffect.NavigateToPractice -> onNavigateToPractice()
                is ProfileEffect.UiLanguageChanged -> onUiLanguageChanged(effect.language)
                ProfileEffect.SignedOut -> onSignedOut()
            }
        }
    }

    Box(modifier = modifier) {
        when (val status = state.status) {
            ProfileStatus.Loading -> ProfileLoading(
                modifier = Modifier.fillMaxSize(),
                onBottomTabSelected = { viewModel.sendIntent(ProfileIntent.BottomTabSelected(it)) },
            )

            is ProfileStatus.Ready -> {
                ProfileContent(
                    modifier = Modifier.fillMaxSize(),
                    content = status.content,
                    onUiLanguageSelected = { viewModel.sendIntent(ProfileIntent.UiLanguageOptionSelected(it)) },
                    onNotificationsToggled = { viewModel.sendIntent(ProfileIntent.NotificationsToggled(it)) },
                    onLogOutClick = { viewModel.sendIntent(ProfileIntent.LogOutClicked) },
                    onBottomTabSelected = { viewModel.sendIntent(ProfileIntent.BottomTabSelected(it)) },
                )
                if (status.content.logOutConfirmVisible) {
                    ProfileLogOutConfirmDialog(
                        onConfirm = { viewModel.sendIntent(ProfileIntent.LogOutConfirmed) },
                        onDismiss = { viewModel.sendIntent(ProfileIntent.LogOutConfirmDismissed) },
                    )
                }
            }

            is ProfileStatus.Error -> ProfileError(
                modifier = Modifier.fillMaxSize(),
                error = status.error,
                onBottomTabSelected = { viewModel.sendIntent(ProfileIntent.BottomTabSelected(it)) },
            )
        }
    }
}