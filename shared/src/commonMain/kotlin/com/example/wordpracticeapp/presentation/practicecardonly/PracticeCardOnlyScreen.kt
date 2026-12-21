package com.example.wordpracticeapp.presentation.practicecardonly

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayErrorContent
import com.example.wordpracticeapp.presentation.practicecardonly.viewmodel.PracticeCardOnlyEffect
import com.example.wordpracticeapp.presentation.practicecardonly.viewmodel.PracticeCardOnlyIntent
import com.example.wordpracticeapp.presentation.practicecardonly.viewmodel.PracticeCardOnlyStatus
import com.example.wordpracticeapp.presentation.practicecardonly.viewmodel.PracticeCardOnlyViewModel
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PracticeCardOnlyScreen(
    onNavigateBack: () -> Unit,
    onNavigateToResult: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PracticeCardOnlyViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.sendIntent(PracticeCardOnlyIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                PracticeCardOnlyEffect.NavigateBack -> onNavigateBack()
                PracticeCardOnlyEffect.NavigateToResult -> onNavigateToResult()
            }
        }
    }

    val onBackClick = { viewModel.sendIntent(PracticeCardOnlyIntent.BackClicked) }

    when (val status = state.status) {
        PracticeCardOnlyStatus.Loading -> PracticeCardOnlyLoading(
            onBackClick = onBackClick,
            modifier = modifier.fillMaxSize(),
        )

        is PracticeCardOnlyStatus.Error -> PracticeGameplayErrorContent(
            error = status.error,
            onBackClick = onBackClick,
            onRetryClick = { viewModel.sendIntent(PracticeCardOnlyIntent.Opened) },
            modifier = modifier.fillMaxSize(),
        )

        is PracticeCardOnlyStatus.Ready -> PracticeCardOnlyContent(
            content = status.content,
            onBackClick = onBackClick,
            onRevealClick = { viewModel.sendIntent(PracticeCardOnlyIntent.CardRevealClicked(it)) },
            onNextPageClick = { viewModel.sendIntent(PracticeCardOnlyIntent.NextPageClicked) },
            onFinishClick = { viewModel.sendIntent(PracticeCardOnlyIntent.FinishClicked) },
            modifier = modifier.fillMaxSize(),
        )
    }
}
