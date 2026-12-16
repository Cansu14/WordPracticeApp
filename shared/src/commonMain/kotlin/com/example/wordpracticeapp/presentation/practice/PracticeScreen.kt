package com.example.wordpracticeapp.presentation.practice

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.domain.practice.PracticeSessionLaunch
import com.example.wordpracticeapp.presentation.practice.viewmodel.PracticeEffect
import com.example.wordpracticeapp.presentation.practice.viewmodel.PracticeIntent
import com.example.wordpracticeapp.presentation.practice.viewmodel.PracticeStatus
import com.example.wordpracticeapp.presentation.practice.viewmodel.PracticeViewModel
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PracticeScreen(
    onNavigateToFilterCards: () -> Unit,
    onNavigateToPracticeSession: (PracticeSessionLaunch) -> Unit,
    viewModel: PracticeViewModel = koinViewModel(),
    modifier: Modifier = Modifier,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.sendIntent(PracticeIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                PracticeEffect.NavigateToFilterCards -> onNavigateToFilterCards()
                is PracticeEffect.NavigateToPracticeSession -> onNavigateToPracticeSession(effect.launch)
            }
        }
    }

    Box(modifier = modifier) {
        when (val status = state.status) {
            PracticeStatus.Loading -> PracticeLoading(modifier = Modifier.fillMaxSize())

            is PracticeStatus.Ready -> PracticeContent(
                modifier = Modifier.fillMaxSize(),
                content = status.content,
                onCategoryChipClick = { viewModel.sendIntent(PracticeIntent.CategoryChipClicked(it)) },
                onFilterCardsClick = { viewModel.sendIntent(PracticeIntent.FilterCardsClicked) },
                onStartPracticeClick = { viewModel.sendIntent(PracticeIntent.StartPracticeClicked) },
            )

            is PracticeStatus.Error -> PracticeError(
                error = status.error,
                modifier = Modifier.fillMaxSize(),
            )
        }
    }
}