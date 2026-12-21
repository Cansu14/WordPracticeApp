package com.example.wordpracticeapp.presentation.practicewriting

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayErrorContent
import com.example.wordpracticeapp.presentation.practicewriting.viewmodel.PracticeWritingEffect
import com.example.wordpracticeapp.presentation.practicewriting.viewmodel.PracticeWritingIntent
import com.example.wordpracticeapp.presentation.practicewriting.viewmodel.PracticeWritingStatus
import com.example.wordpracticeapp.presentation.practicewriting.viewmodel.PracticeWritingViewModel
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PracticeWritingScreen(
    onNavigateBack: () -> Unit,
    onNavigateToResult: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PracticeWritingViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.sendIntent(PracticeWritingIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                PracticeWritingEffect.NavigateBack -> onNavigateBack()
                PracticeWritingEffect.NavigateToResult -> onNavigateToResult()
            }
        }
    }

    val onBackClick = { viewModel.sendIntent(PracticeWritingIntent.BackClicked) }

    when (val status = state.status) {
        PracticeWritingStatus.Loading -> PracticeWritingLoading(
            onBackClick = onBackClick,
            modifier = modifier.fillMaxSize(),
        )

        is PracticeWritingStatus.Error -> PracticeGameplayErrorContent(
            error = status.error,
            onBackClick = onBackClick,
            onRetryClick = { viewModel.sendIntent(PracticeWritingIntent.Opened) },
            modifier = modifier.fillMaxSize(),
        )

        is PracticeWritingStatus.Ready -> PracticeWritingContent(
            content = status.content,
            onBackClick = onBackClick,
            onAnswerChanged = { viewModel.sendIntent(PracticeWritingIntent.AnswerChanged(it)) },
            onHintClick = { viewModel.sendIntent(PracticeWritingIntent.HintClicked) },
            onCheckClick = { viewModel.sendIntent(PracticeWritingIntent.CheckClicked) },
            onNextClick = { viewModel.sendIntent(PracticeWritingIntent.NextClicked) },
            onFinishClick = { viewModel.sendIntent(PracticeWritingIntent.FinishClicked) },
            modifier = modifier.fillMaxSize(),
        )
    }
}
