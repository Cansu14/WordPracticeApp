package com.example.wordpracticeapp.presentation.addcategory

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.domain.editcategories.UserCategoryWithWordCount
import com.example.wordpracticeapp.presentation.addcategory.viewmodel.AddCategoryEffect
import com.example.wordpracticeapp.presentation.addcategory.viewmodel.AddCategoryIntent
import com.example.wordpracticeapp.presentation.addcategory.viewmodel.AddCategoryStatus
import com.example.wordpracticeapp.presentation.addcategory.viewmodel.AddCategoryViewModel
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeAnimatedBottomSheet
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSheetMotion
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel

internal val ADD_CATEGORY_SHEET_EXIT_HOLD_MS = WordPracticeSheetMotion.EXIT_HOLD_MS

@Composable
fun AddCategorySheet(
    visible: Boolean,
    hostKey: String,
    onDismiss: () -> Unit,
    onCategoryCreated: (UserCategoryWithWordCount) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AddCategoryViewModel = koinViewModel(key = hostKey),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var cachedStatus by remember { mutableStateOf<AddCategoryStatus?>(null) }
    when (val status = state.status) {
        is AddCategoryStatus.Form,
        AddCategoryStatus.Loading,
        -> cachedStatus = status
    }
    val activeStatus = cachedStatus ?: return
    val saving = (activeStatus as? AddCategoryStatus.Form)?.saving == true

    LaunchedEffect(visible) {
        if (visible) {
            viewModel.sendIntent(AddCategoryIntent.Opened)
        } else {
            delay(ADD_CATEGORY_SHEET_EXIT_HOLD_MS)
            cachedStatus = null
        }
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                AddCategoryEffect.Dismiss -> onDismiss()
                is AddCategoryEffect.Created -> onCategoryCreated(effect.category)
            }
        }
    }

    WordPracticeAnimatedBottomSheet(
        visible = visible,
        onScrimClick = { viewModel.sendIntent(AddCategoryIntent.CancelClicked) },
        scrimEnabled = !saving,
        sheetBackground = WordPracticeTheme.colors.surface,
        modifier = modifier,
    ) {
        when (activeStatus) {
            AddCategoryStatus.Loading -> AddCategoryLoading()
            is AddCategoryStatus.Form -> AddCategoryContent(
                nameInput = activeStatus.nameInput,
                saving = activeStatus.saving,
                saveError = activeStatus.saveError,
                onNameChange = { viewModel.sendIntent(AddCategoryIntent.NameChanged(it)) },
                onSaveClick = { viewModel.sendIntent(AddCategoryIntent.SaveClicked) },
                onCancelClick = { viewModel.sendIntent(AddCategoryIntent.CancelClicked) },
            )
        }
    }
}
