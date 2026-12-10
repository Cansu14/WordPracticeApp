package com.example.wordpracticeapp.presentation.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeEffect
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeIntent
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeStatus
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeViewModel
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onNavigateToPractice: () -> Unit = {},
    onNavigateToWords: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
) {
    val viewModel: HomeViewModel = koinViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(viewModel) {
        viewModel.sendIntent(HomeIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                HomeEffect.NavigateToPractice -> onNavigateToPractice()
                HomeEffect.NavigateToWords -> onNavigateToWords()
                HomeEffect.NavigateToProfile -> onNavigateToProfile()
                is HomeEffect.NavigateToMainTab -> Unit
            }
        }
    }

    when (val status = state.status) {
        HomeStatus.Loading -> HomeLoading(modifier = modifier)

        is HomeStatus.Ready -> HomeContent(
            modifier = modifier,
            content = status.content,
            onWotdActionClick = { viewModel.sendIntent(HomeIntent.WotdActionClicked) },
            onPracticeSummaryClick = { viewModel.sendIntent(HomeIntent.PracticeSummaryClicked) },
            onDeleteWordClick = { viewModel.sendIntent(HomeIntent.DeleteWordClicked(it)) },
            onBottomTabSelected = { viewModel.sendIntent(HomeIntent.BottomTabSelected(it)) },
        )

        is HomeStatus.Error -> HomeError(
            modifier = modifier,
            error = status.error,
            onRetryClick = { viewModel.sendIntent(HomeIntent.RetryClicked) },
            onBottomTabSelected = { viewModel.sendIntent(HomeIntent.BottomTabSelected(it)) },
        )
    }
}