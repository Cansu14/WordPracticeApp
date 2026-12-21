package com.example.wordpracticeapp.presentation.addword

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.addword.viewmodel.AddWordEffect
import com.example.wordpracticeapp.presentation.addword.viewmodel.AddWordIntent
import com.example.wordpracticeapp.presentation.addword.viewmodel.AddWordStatus
import com.example.wordpracticeapp.presentation.addword.viewmodel.AddWordViewModel
import com.example.wordpracticeapp.presentation.addword.viewmodel.MissingTranslationPromptState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.addcategory.ADD_CATEGORY_SHEET_EXIT_HOLD_MS
import com.example.wordpracticeapp.presentation.addcategory.AddCategorySheet
import com.example.wordpracticeapp.presentation.addcategory.viewmodel.AddCategoryHostKey
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import kotlinx.coroutines.delay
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
            var addCategorySheetMounted by remember { mutableStateOf(false) }
            if (content.addCategorySheetOpen) {
                addCategorySheetMounted = true
            }
            LaunchedEffect(content.addCategorySheetOpen) {
                if (!content.addCategorySheetOpen) {
                    delay(ADD_CATEGORY_SHEET_EXIT_HOLD_MS)
                    addCategorySheetMounted = false
                }
            }
            Box(modifier.fillMaxSize()) {
                AddWordContent(
                    content = content,
                    onBackClick = { viewModel.sendIntent(AddWordIntent.BackClicked) },
                    onTermChange = { viewModel.sendIntent(AddWordIntent.TermChanged(it)) },
                    onNoteChange = { viewModel.sendIntent(AddWordIntent.NoteChanged(it)) },
                    onCategoryToggle = { viewModel.sendIntent(AddWordIntent.CategoryToggled(it)) },
                    onAddCategoryClick = { viewModel.sendIntent(AddWordIntent.AddCategoryClicked) },
                    onSaveClick = { viewModel.sendIntent(AddWordIntent.SaveClicked) },
                    modifier = Modifier.fillMaxSize(),
                )
                if (addCategorySheetMounted) {
                    AddCategorySheet(
                        visible = content.addCategorySheetOpen,
                        hostKey = AddCategoryHostKey.ADD_WORD,
                        onDismiss = { viewModel.sendIntent(AddWordIntent.AddCategorySheetDismissed) },
                        onCategoryCreated = { category ->
                            viewModel.sendIntent(AddWordIntent.CategoryCreatedFromSheet(category))
                        },
                        modifier = Modifier.fillMaxSize(),
                    )
                }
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