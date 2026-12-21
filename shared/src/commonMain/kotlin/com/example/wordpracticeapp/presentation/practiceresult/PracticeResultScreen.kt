package com.example.wordpracticeapp.presentation.practiceresult

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.domain.practice.PracticeSessionResult
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeGameplayErrorContent
import com.example.wordpracticeapp.presentation.practiceresult.viewmodel.PracticeResultEffect
import com.example.wordpracticeapp.presentation.practiceresult.viewmodel.PracticeResultIntent
import com.example.wordpracticeapp.presentation.practiceresult.viewmodel.PracticeResultStatus
import com.example.wordpracticeapp.presentation.practiceresult.viewmodel.PracticeResultViewModel
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PracticeResultScreen(
    onNavigateRestart: () -> Unit,
    onNavigateToPracticeTab: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: PracticeResultViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val colors = WordPracticeTheme.colors
    val cardShape = RoundedCornerShape(WordPracticeRadii.xl)

    LaunchedEffect(Unit) {
        viewModel.sendIntent(PracticeResultIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                PracticeResultEffect.NavigateRestart -> onNavigateRestart()
                PracticeResultEffect.NavigateToPracticeTab -> onNavigateToPracticeTab()
            }
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.sheetScrim)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                role = Role.Button,
                onClick = { viewModel.sendIntent(PracticeResultIntent.DoneClicked) },
            ),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = WordPracticeDimens.practiceResultDialogHorizontalMargin)
                .clip(cardShape)
                .background(colors.surface, cardShape)
                .border(
                    width = WordPracticeDimens.fieldBorderWidth,
                    color = colors.border,
                    shape = cardShape,
                )
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = {},
                ),
        ) {
            when (val status = state.status) {
                PracticeResultStatus.Loading -> PracticeResultLoading(
                    onBackClick = { viewModel.sendIntent(PracticeResultIntent.DoneClicked) },
                    modifier = Modifier.fillMaxWidth(),
                )

                is PracticeResultStatus.Error -> PracticeGameplayErrorContent(
                    error = status.error,
                    onBackClick = { viewModel.sendIntent(PracticeResultIntent.DoneClicked) },
                    onRetryClick = { viewModel.sendIntent(PracticeResultIntent.Opened) },
                    modifier = Modifier.fillMaxWidth(),
                )

                is PracticeResultStatus.Ready -> when (val result = status.result) {
                    is PracticeSessionResult.Scored -> PracticeResultScoredContent(
                        result = result,
                        onRestartClick = { viewModel.sendIntent(PracticeResultIntent.RestartClicked) },
                        onDoneClick = { viewModel.sendIntent(PracticeResultIntent.DoneClicked) },
                    )

                    is PracticeSessionResult.CardOnlySummary -> PracticeResultCardOnlyContent(
                        result = result,
                        onRestartClick = { viewModel.sendIntent(PracticeResultIntent.RestartClicked) },
                        onDoneClick = { viewModel.sendIntent(PracticeResultIntent.DoneClicked) },
                    )
                }
            }
        }
    }
}
