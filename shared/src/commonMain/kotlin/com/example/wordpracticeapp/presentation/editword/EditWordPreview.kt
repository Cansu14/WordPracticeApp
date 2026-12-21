package com.example.wordpracticeapp.presentation.editword

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.domain.setcategory.SetCategoryLoadError
import com.example.wordpracticeapp.presentation.editword.viewmodel.EditWordCategoriesState
import com.example.wordpracticeapp.presentation.editword.viewmodel.EditWordCategoryChip
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticePreview
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

private const val EDIT_WORD_PREVIEW_HEIGHT_DP = 440

@Preview(
    name = "Edit word — light",
    widthDp = WordPracticePreview.PHONE_WIDTH_DP,
    heightDp = EDIT_WORD_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_LIGHT,
)
@Composable
internal fun EditWordContentPreviewLight() {
    EditWordPreviewTheme(dark = false) {
        EditWordReadyPreviewBody()
    }
}

@Preview(
    name = "Edit word — dark",
    widthDp = WordPracticePreview.PHONE_WIDTH_DP,
    heightDp = EDIT_WORD_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_DARK,
)
@Composable
internal fun EditWordContentPreviewDark() {
    EditWordPreviewTheme(dark = true) {
        EditWordReadyPreviewBody()
    }
}

@Preview(
    name = "Edit word — load error",
    widthDp = WordPracticePreview.PHONE_WIDTH_DP,
    heightDp = EDIT_WORD_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_LIGHT,
)
@Composable
internal fun EditWordContentPreviewLoadError() {
    EditWordPreviewTheme(dark = false) {
        EditWordContent(
            categoriesState = EditWordCategoriesState.Error(SetCategoryLoadError.Network),
            selectedCategoryId = null,
            noteInput = "",
            saving = false,
            saveError = null,
            onCategoryToggle = {},
            onNoteChange = {},
            onSaveClick = {},
            onCancelClick = {},
        )
    }
}

@Composable
private fun EditWordReadyPreviewBody() {
    val categories = editWordPreviewCategories()
    EditWordContent(
        categoriesState = EditWordCategoriesState.Ready(categories),
        selectedCategoryId = categories.first().id,
        noteInput = "heard in a podcast",
        saving = false,
        saveError = null,
        onCategoryToggle = {},
        onNoteChange = {},
        onSaveClick = {},
        onCancelClick = {},
    )
}

@Composable
private fun EditWordPreviewTheme(
    dark: Boolean,
    content: @Composable () -> Unit,
) {
    WordPracticeTheme(
        appearance = if (dark) AppearanceMode.Dark else AppearanceMode.Light,
    ) {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            content()
        }
    }
}

private fun editWordPreviewCategories() = listOf(
    EditWordCategoryChip("1", "Time"),
    EditWordCategoryChip("2", "Personality"),
    EditWordCategoryChip("3", "Communication"),
    EditWordCategoryChip("4", "Emotions"),
    EditWordCategoryChip("5", "Nature"),
    EditWordCategoryChip("6", "Travel"),
    EditWordCategoryChip("7", "Food"),
    EditWordCategoryChip("8", "Work"),
)
