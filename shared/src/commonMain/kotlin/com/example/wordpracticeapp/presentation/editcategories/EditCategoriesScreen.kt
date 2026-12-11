package com.example.wordpracticeapp.presentation.editcategories

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.presentation.editcategories.viewmodel.AddCategorySheetState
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

    LaunchedEffect(viewModel) {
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
        EditCategoriesStatus.Loading -> EditCategoriesLoading(modifier.fillMaxSize())

        is EditCategoriesStatus.Ready -> {
            val sheet = status.content.addCategorySheet
            Box(modifier.fillMaxSize()) {
                EditCategoriesContent(
                    categories = status.content.categories,
                    deletingCategoryIds = status.content.deletingCategoryIds,
                    onBackClick = { viewModel.sendIntent(EditCategoriesIntent.BackClicked) },
                    onAddCategoryClick = { viewModel.sendIntent(EditCategoriesIntent.AddCategoryClicked) },
                    onDeleteCategoryClick = { viewModel.sendIntent(EditCategoriesIntent.DeleteCategoryClicked(it)) },
                    modifier = Modifier.fillMaxSize(),
                )
                AnimatedAddCategorySheetHost(
                    sheet = sheet,
                    onNameChange = { viewModel.sendIntent(EditCategoriesIntent.AddCategoryNameChanged(it)) },
                    onSaveClick = { viewModel.sendIntent(EditCategoriesIntent.AddCategorySaveClicked) },
                    onDismiss = { viewModel.sendIntent(EditCategoriesIntent.AddCategorySheetDismissed) },
                    modifier = Modifier.fillMaxSize(),
                )
            }
        }

        is EditCategoriesStatus.Error -> EditCategoriesError(
            error = status.error,
            onBackClick = { viewModel.sendIntent(EditCategoriesIntent.BackClicked) },
            onRetryClick = { viewModel.sendIntent(EditCategoriesIntent.RetryClicked) },
            modifier = modifier.fillMaxSize(),
        )
    }
}