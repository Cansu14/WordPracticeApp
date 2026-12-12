package com.example.wordpracticeapp.presentation.addword

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.addword.viewmodel.AddWordEffect
import com.example.wordpracticeapp.presentation.addword.viewmodel.AddWordIntent
import com.example.wordpracticeapp.presentation.addword.viewmodel.AddWordStatus
import com.example.wordpracticeapp.presentation.addword.viewmodel.AddWordViewModel
import com.example.wordpracticeapp.presentation.addword.viewmodel.MissingTranslationPromptState
import com.example.wordpracticeapp.presentation.editcategories.AnimatedAddCategorySheetHost
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun AddWordScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AddWordViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.sendIntent(AddWordIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                AddWordEffect.NavigateBack -> onNavigateBack()
            }
        }
    }

    when (val status = state.status) {
        AddWordStatus.Loading -> AddWordLoading(
            onBackClick = { viewModel.sendIntent(AddWordIntent.BackClicked) },
            modifier = modifier.fillMaxSize(),
        )

        is AddWordStatus.Ready -> {
            val content = status.content
            Box(modifier.fillMaxSize()) {
                AddWordContent(
                    content = content,
                    onBackClick = { viewModel.sendIntent(AddWordIntent.BackClicked) },
                    onTermChange = { viewModel.sendIntent(AddWordIntent.TermChanged(it)) },
                    onCategoryToggle = { viewModel.sendIntent(AddWordIntent.CategoryToggled(it)) },
                    onAddCategoryClick = { viewModel.sendIntent(AddWordIntent.AddCategoryClicked) },
                    onSaveClick = { viewModel.sendIntent(AddWordIntent.SaveClicked) },
                    modifier = Modifier.fillMaxSize(),
                )
                AnimatedAddCategorySheetHost(
                    sheet = content.addCategorySheet,
                    onNameChange = { viewModel.sendIntent(AddWordIntent.AddCategoryNameChanged(it)) },
                    onSaveClick = { viewModel.sendIntent(AddWordIntent.AddCategorySaveClicked) },
                    onDismiss = { viewModel.sendIntent(AddWordIntent.AddCategorySheetDismissed) },
                    modifier = Modifier.fillMaxSize(),
                )
                when (content.missingTranslationPrompt) {
                    MissingTranslationPromptState.Hidden -> Unit
                    MissingTranslationPromptState.Visible -> {
                        AddWordMissingTranslationDialog(
                            onConfirm = { viewModel.sendIntent(AddWordIntent.SaveWithoutTranslationConfirmed) },
                            onDismiss = { viewModel.sendIntent(AddWordIntent.SaveWithoutTranslationDismissed) },
                        )
                    }
                }
            }
        }

        is AddWordStatus.Error -> AddWordError(
            error = status.error,
            onBackClick = { viewModel.sendIntent(AddWordIntent.BackClicked) },
            modifier = modifier.fillMaxSize(),
        )
    }
}