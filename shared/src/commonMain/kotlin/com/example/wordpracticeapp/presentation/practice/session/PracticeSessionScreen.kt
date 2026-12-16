package com.example.wordpracticeapp.presentation.practice.session

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.practice.session.viewmodel.PracticeSessionEffect
import com.example.wordpracticeapp.presentation.practice.session.viewmodel.PracticeSessionIntent
import com.example.wordpracticeapp.presentation.practice.session.viewmodel.PracticeSessionStatus
import com.example.wordpracticeapp.presentation.practice.session.viewmodel.PracticeSessionViewModel
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PracticeSessionScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PracticeSessionViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.sendIntent(PracticeSessionIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                PracticeSessionEffect.NavigateBack -> onNavigateBack()
            }
        }
    }

    val onBackClick = { viewModel.sendIntent(PracticeSessionIntent.BackClicked) }

    when (val status = state.status) {
        PracticeSessionStatus.Loading -> PracticeSessionLoading(
            onBackClick = onBackClick,
            modifier = modifier.fillMaxSize(),
        )

        PracticeSessionStatus.LaunchLoadFailed -> PracticeSessionErrorContent(
            onBackClick = onBackClick,
            onRetryClick = { viewModel.sendIntent(PracticeSessionIntent.Opened) },
            modifier = modifier.fillMaxSize(),
        )

        is PracticeSessionStatus.Ready -> PracticeSessionContent(
            launch = status.launch,
            onBackClick = onBackClick,
            modifier = modifier.fillMaxSize(),
        )
    }
}