package com.example.wordpracticeapp.presentation.filtercards

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.filtercards.viewmodel.FilterCardsEffect
import com.example.wordpracticeapp.presentation.filtercards.viewmodel.FilterCardsIntent
import com.example.wordpracticeapp.presentation.filtercards.viewmodel.FilterCardsStatus
import com.example.wordpracticeapp.presentation.filtercards.viewmodel.FilterCardsViewModel
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun FilterCardsScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: FilterCardsViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.sendIntent(FilterCardsIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                FilterCardsEffect.NavigateBack -> onNavigateBack()
            }
        }
    }

    val onBackClick = { viewModel.sendIntent(FilterCardsIntent.BackClicked) }

    when (val status = state.status) {
        FilterCardsStatus.Loading -> FilterCardsLoading(
            onBackClick = onBackClick,
            modifier = modifier.fillMaxSize(),
        )

        is FilterCardsStatus.Error -> FilterCardsErrorContent(
            error = status.error,
            onBackClick = onBackClick,
            onRetryClick = { viewModel.sendIntent(FilterCardsIntent.Opened) },
            modifier = modifier.fillMaxSize(),
        )

        is FilterCardsStatus.Ready -> FilterCardsContent(
            content = status.content,
            onBackClick = onBackClick,
            onLanguageDirectionSelected = {
                viewModel.sendIntent(FilterCardsIntent.LanguageDirectionSelected(it))
            },
            onChallengeModeSelected = {
                viewModel.sendIntent(FilterCardsIntent.ChallengeModeSelected(it))
            },
            onCardCountSelected = {
                viewModel.sendIntent(FilterCardsIntent.CardCountSelected(it))
            },
            onApplyFiltersClick = {
                viewModel.sendIntent(FilterCardsIntent.ApplyFiltersClicked)
            },
            modifier = modifier.fillMaxSize(),
        )
    }
}