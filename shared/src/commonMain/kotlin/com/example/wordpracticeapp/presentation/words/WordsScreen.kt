package com.example.wordpracticeapp.presentation.words

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.words.viewmodel.WordsEffect
import com.example.wordpracticeapp.presentation.words.viewmodel.WordsIntent
import com.example.wordpracticeapp.presentation.words.viewmodel.WordsStatus
import com.example.wordpracticeapp.presentation.setcategory.SetCategorySheet
import com.example.wordpracticeapp.presentation.words.viewmodel.WordsViewModel
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun WordsScreen(
    onNavigateToHome: () -> Unit,
    viewModel: WordsViewModel = koinViewModel(),
    onNavigateToPractice: () -> Unit = {},
    onNavigateToProfile: () -> Unit = {},
    onNavigateToAddWord: () -> Unit = {},
    onNavigateToEditCategories: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.sendIntent(WordsIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                WordsEffect.NavigateToHome -> onNavigateToHome()
                WordsEffect.NavigateToPractice -> onNavigateToPractice()
                WordsEffect.NavigateToProfile -> onNavigateToProfile()
                WordsEffect.NavigateToAddWord -> onNavigateToAddWord()
                WordsEffect.NavigateToEditCategories -> onNavigateToEditCategories()
            }
        }
    }

    Box(modifier = modifier) {
        when (val status = state.status) {
            WordsStatus.Loading -> WordsLoading(modifier = Modifier.fillMaxSize())

            is WordsStatus.Ready -> {
                WordsContent(
                    modifier = Modifier.fillMaxSize(),
                    visibleWords = status.content.visibleWords,
                    searchQuery = status.content.searchQuery,
                    categories = status.content.categories,
                    categoryFilter = status.content.categoryFilter,
                    deletingWordIds = status.content.deletingWordIds,
                    overlayBlocksWordActions = status.content.setCategoryLaunch != null,
                    onSearchQueryChange = { viewModel.sendIntent(WordsIntent.SearchQueryChanged(it)) },
                    onCategoryChipClick = { viewModel.sendIntent(WordsIntent.CategoryChipClicked(it)) },
                    onWordCardClick = { viewModel.sendIntent(WordsIntent.WordCardClicked(it)) },
                    onDeleteWordClick = { viewModel.sendIntent(WordsIntent.DeleteWordClicked(it)) },
                    onAddWordClick = { viewModel.sendIntent(WordsIntent.AddWordClicked) },
                    onEditCategoriesClick = { viewModel.sendIntent(WordsIntent.EditCategoriesClicked) },
                    onBottomTabSelected = { viewModel.sendIntent(WordsIntent.BottomTabSelected(it)) },
                )
                status.content.setCategoryLaunch?.let { launch ->
                    key(launch.wordId) {
                        SetCategorySheet(
                            launch = launch,
                            onDismiss = { viewModel.sendIntent(WordsIntent.SetCategoryDismissed) },
                            onSaved = { _, _, _ ->
                                viewModel.sendIntent(WordsIntent.SetCategoryDismissed)
                            },
                        )
                    }
                }
            }

            is WordsStatus.Error -> WordsError(
                modifier = Modifier.fillMaxSize(),
                error = status.error,
                onRetryClick = { viewModel.sendIntent(WordsIntent.RetryClicked) },
                onBottomTabSelected = { viewModel.sendIntent(WordsIntent.BottomTabSelected(it)) },
            )
        }
    }
}