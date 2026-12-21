package com.example.wordpracticeapp.presentation.practicemultiplechoice

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayErrorContent
import com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel.PracticeMultipleChoiceEffect
import com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel.PracticeMultipleChoiceIntent
import com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel.PracticeMultipleChoiceStatus
import com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel.PracticeMultipleChoiceViewModel
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PracticeMultipleChoiceScreen(
    onNavigateBack: () -> Unit,
    onNavigateToResult: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PracticeMultipleChoiceViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.sendIntent(PracticeMultipleChoiceIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                PracticeMultipleChoiceEffect.NavigateBack -> onNavigateBack()
                PracticeMultipleChoiceEffect.NavigateToResult -> onNavigateToResult()
            }
        }
    }

    val onBackClick = { viewModel.sendIntent(PracticeMultipleChoiceIntent.BackClicked) }

    when (val status = state.status) {
        PracticeMultipleChoiceStatus.Loading -> PracticeMultipleChoiceLoading(
            onBackClick = onBackClick,
            modifier = modifier.fillMaxSize(),
        )

        is PracticeMultipleChoiceStatus.Error -> PracticeGameplayErrorContent(
            error = status.error,
            onBackClick = onBackClick,
            onRetryClick = { viewModel.sendIntent(PracticeMultipleChoiceIntent.Opened) },
            modifier = modifier.fillMaxSize(),
        )

        is PracticeMultipleChoiceStatus.Ready -> PracticeMultipleChoiceContent(
            content = status.content,
            onBackClick = onBackClick,
            onOptionSelected = { wordId, option ->
                viewModel.sendIntent(PracticeMultipleChoiceIntent.OptionSelected(wordId, option))
            },
            onApplyClick = { viewModel.sendIntent(PracticeMultipleChoiceIntent.ApplyClicked) },
            onNextPageClick = { viewModel.sendIntent(PracticeMultipleChoiceIntent.NextPageClicked) },
            onFinishClick = { viewModel.sendIntent(PracticeMultipleChoiceIntent.FinishClicked) },
            modifier = modifier.fillMaxSize(),
        )
    }
}
