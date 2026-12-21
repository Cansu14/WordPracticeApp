package com.example.wordpracticeapp.presentation.editcategories

import androidx.compose.runtime.Composable
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeTextFieldDialog
import com.example.wordpracticeapp.presentation.editcategories.viewmodel.EditCategoryNameError
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.editCategoryNameErrorMessage

@Composable
internal fun EditCategoryNameDialog(
    draft: String,
    saving: Boolean,
    error: EditCategoryNameError?,
    onDraftChange: (String) -> Unit,
    onSave: () -> Unit,
    onDismiss: () -> Unit,
) {
    val strings = LocalUiStrings.current
    WordPracticeTextFieldDialog(
        title = strings.editCategoriesEditCategoryTitle,
        draft = draft,
        label = strings.editCategoriesEditCategoryLabel,
        placeholder = strings.editCategoriesEditCategoryPlaceholder,
        saveLabel = strings.editCategoriesEditCategorySave,
        cancelLabel = strings.editCategoriesEditCategoryCancel,
        saving = saving,
        errorMessage = error?.let { strings.editCategoryNameErrorMessage(it) },
        onDraftChange = onDraftChange,
        onSave = onSave,
        onDismiss = onDismiss,
    )
}
