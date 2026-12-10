package com.example.wordpracticeapp.presentation.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeEffect
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeIntent
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeStatus
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeViewModel
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onNavigateToPractice: () -> Unit = {},
) {
    val viewModel: HomeViewModel = koinViewModel()
    val state by viewModel.state.collectAsStateWithLifecycle()
    val strings = LocalUiStrings.current

    LaunchedEffect(viewModel) {
        viewModel.sendIntent(HomeIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                HomeEffect.NavigateToPractice -> onNavigateToPractice()
            }
        }
    }

    when (val status = state.status) {
        HomeStatus.Loading -> HomeLoading(modifier = modifier)

        HomeStatus.Ready -> HomeContent(
            modifier = modifier,
            title = strings.homeTitle,
            subtitle = strings.homeSubtitle,
            startPracticeLabel = strings.homeStartPracticeLabel,
            onStartPractice = { viewModel.sendIntent(HomeIntent.StartPracticeClicked) },
        )
    }
}