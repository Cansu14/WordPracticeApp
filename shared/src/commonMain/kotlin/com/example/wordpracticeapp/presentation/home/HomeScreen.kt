package com.example.wordpracticeapp.presentation.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeEffect
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeIntent
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeStatus
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeViewModel
import com.example.wordpracticeapp.presentation.setcategory.SetCategorySheet
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = koinViewModel(),
    onNavigateToPractice: () -> Unit = {},
    onNavigateToWords: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.sendIntent(HomeIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                HomeEffect.NavigateToPractice -> onNavigateToPractice()
                HomeEffect.NavigateToWords -> onNavigateToWords()
                HomeEffect.NavigateToProfile -> onNavigateToProfile()
            }
        }
    }

    Box(modifier = modifier) {
        when (val status = state.status) {
            HomeStatus.Loading -> HomeLoading(
                modifier = Modifier.fillMaxSize(),
                onBottomTabSelected = { viewModel.sendIntent(HomeIntent.BottomTabSelected(it)) },
            )

            is HomeStatus.Ready -> {
                HomeContent(
                    modifier = Modifier.fillMaxSize(),
                    content = status.content,
                    onWotdActionClick = { viewModel.sendIntent(HomeIntent.WotdActionClicked) },
                    onPracticeSummaryClick = { viewModel.sendIntent(HomeIntent.PracticeSummaryClicked) },
                    onWordCardClick = { viewModel.sendIntent(HomeIntent.WordCardClicked(it)) },
                    onDeleteWordClick = { viewModel.sendIntent(HomeIntent.DeleteWordClicked(it)) },
                    onBottomTabSelected = { viewModel.sendIntent(HomeIntent.BottomTabSelected(it)) },
                )
                status.content.setCategoryLaunch?.let { launch ->
                    key(launch.wordId) {
                        SetCategorySheet(
                            launch = launch,
                            onDismiss = { viewModel.sendIntent(HomeIntent.SetCategoryDismissed) },
                            onSaved = { _, _, _ ->
                                viewModel.sendIntent(HomeIntent.SetCategoryDismissed)
                            },
                        )
                    }
                }
            }

            is HomeStatus.Error -> HomeError(
                error = status.error,
                modifier = Modifier.fillMaxSize(),
                onBottomTabSelected = { viewModel.sendIntent(HomeIntent.BottomTabSelected(it)) },
            )
        }
    }
}