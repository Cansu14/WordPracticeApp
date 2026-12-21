package com.example.wordpracticeapp.presentation.editcategories

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.addcategory.ADD_CATEGORY_SHEET_EXIT_HOLD_MS
import com.example.wordpracticeapp.presentation.addcategory.AddCategorySheet
import kotlinx.coroutines.delay
import com.example.wordpracticeapp.presentation.addcategory.viewmodel.AddCategoryHostKey
import com.example.wordpracticeapp.presentation.editcategories.viewmodel.EditCategoriesEffect
import com.example.wordpracticeapp.presentation.editcategories.viewmodel.EditCategoriesIntent
import com.example.wordpracticeapp.presentation.editcategories.viewmodel.EditCategoriesStatus
import com.example.wordpracticeapp.presentation.editcategories.viewmodel.EditCategoriesViewModel
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun EditCategoriesScreen(
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditCategoriesViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.sendIntent(EditCategoriesIntent.Opened)
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                EditCategoriesEffect.NavigateBack -> onNavigateBack()
            }
        }
    }

    when (val status = state.status) {
        EditCategoriesStatus.Loading -> EditCategoriesLoading(
            onBackClick = { viewModel.sendIntent(EditCategoriesIntent.BackClicked) },
            modifier = modifier.fillMaxSize(),
        )

        is EditCategoriesStatus.Ready -> {
            var addCategorySheetMounted by remember { mutableStateOf(false) }
            if (status.content.addCategorySheetOpen) {
                addCategorySheetMounted = true
            }
            LaunchedEffect(status.content.addCategorySheetOpen) {
                if (!status.content.addCategorySheetOpen) {
                    delay(ADD_CATEGORY_SHEET_EXIT_HOLD_MS)
                    addCategorySheetMounted = false
                }
            }
            Box(modifier.fillMaxSize()) {
                EditCategoriesContent(
                    content = status.content,
                    onBackClick = { viewModel.sendIntent(EditCategoriesIntent.BackClicked) },
                    onAddCategoryClick = { viewModel.sendIntent(EditCategoriesIntent.AddCategoryClicked) },
                    onCategoryClick = { viewModel.sendIntent(EditCategoriesIntent.CategoryClicked(it)) },
                    onDeleteCategoryClick = { viewModel.sendIntent(EditCategoriesIntent.DeleteCategoryClicked(it)) },
                    modifier = Modifier.fillMaxSize(),
                )
                if (status.content.editCategoryVisible) {
                    EditCategoryNameDialog(
                        draft = status.content.editCategoryDraft,
                        saving = status.content.editCategorySaving,
                        error = status.content.editCategoryError,
                        onDraftChange = { viewModel.sendIntent(EditCategoriesIntent.EditCategoryChanged(it)) },
                        onSave = { viewModel.sendIntent(EditCategoriesIntent.EditCategorySaveClicked) },
                        onDismiss = { viewModel.sendIntent(EditCategoriesIntent.EditCategoryDismissed) },
                    )
                }
                if (addCategorySheetMounted) {
                    AddCategorySheet(
                        visible = status.content.addCategorySheetOpen,
                        hostKey = AddCategoryHostKey.EDIT_CATEGORIES,
                        onDismiss = {
                            viewModel.sendIntent(EditCategoriesIntent.AddCategorySheetDismissed)
                        },
                        onCategoryCreated = { category ->
                            viewModel.sendIntent(EditCategoriesIntent.CategoryCreatedFromSheet(category))
                        },
                        modifier = Modifier.fillMaxSize(),
                    )
                }
            }
        }

        is EditCategoriesStatus.Error -> EditCategoriesError(
            error = status.error,
            onBackClick = { viewModel.sendIntent(EditCategoriesIntent.BackClicked) },
            modifier = modifier.fillMaxSize(),
        )
    }
}