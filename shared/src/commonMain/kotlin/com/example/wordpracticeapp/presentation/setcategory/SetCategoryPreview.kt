package com.example.wordpracticeapp.presentation.setcategory

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.domain.setcategory.SetCategoryLoadError
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryCategoriesState
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryChipModel

@Preview(
    name = "Set category sheet — light",
    widthDp = SET_CATEGORY_PREVIEW_WIDTH_DP,
    heightDp = SET_CATEGORY_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun SetCategorySheetPreviewLight() {
    SetCategoryPreviewTheme(dark = false) {
        SetCategorySheetReadyPreviewBody()
    }
}

@Preview(
    name = "Set category sheet — dark",
    widthDp = SET_CATEGORY_PREVIEW_WIDTH_DP,
    heightDp = SET_CATEGORY_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun SetCategorySheetPreviewDark() {
    SetCategoryPreviewTheme(dark = true) {
        SetCategorySheetReadyPreviewBody()
    }
}

@Preview(
    name = "Set category sheet — loading",
    widthDp = SET_CATEGORY_PREVIEW_WIDTH_DP,
    heightDp = SET_CATEGORY_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun SetCategorySheetPreviewLoading() {
    SetCategoryPreviewTheme(dark = false) {
        SetCategorySheetLoadingPreviewBody()
    }
}

@Preview(
    name = "Set category sheet — load error",
    widthDp = SET_CATEGORY_PREVIEW_WIDTH_DP,
    heightDp = SET_CATEGORY_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun SetCategorySheetPreviewLoadError() {
    SetCategoryPreviewTheme(dark = false) {
        SetCategorySheetLoadErrorPreviewBody()
    }
}

@Preview(
    name = "Set category sheet — save error — dark",
    widthDp = SET_CATEGORY_PREVIEW_WIDTH_DP,
    heightDp = SET_CATEGORY_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun SetCategorySheetPreviewSaveErrorDark() {
    SetCategoryPreviewTheme(dark = true) {
        SetCategorySheetSaveErrorPreviewBody()
    }
}

@Composable
private fun SetCategorySheetReadyPreviewBody() {
    SetCategorySheetPreviewScaffold {
        val categories = previewCategories()
        SetCategorySheetLayout(
            categoriesState = SetCategoryCategoriesState.Ready(categories),
            selectedCategoryId = categories.first().id,
            saving = false,
            saveError = null,
            onCategoryToggle = {},
            onSaveClick = {},
            onCancelClick = {},
        )
    }
}

@Composable
private fun SetCategorySheetLoadingPreviewBody() {
    SetCategorySheetPreviewScaffold {
        SetCategorySheetLayout(
            categoriesState = SetCategoryCategoriesState.Loading,
            selectedCategoryId = null,
            saving = false,
            saveError = null,
            onCategoryToggle = {},
            onSaveClick = {},
            onCancelClick = {},
        )
    }
}

@Composable
private fun SetCategorySheetLoadErrorPreviewBody() {
    SetCategorySheetPreviewScaffold {
        SetCategorySheetLayout(
            categoriesState = SetCategoryCategoriesState.Error(SetCategoryLoadError.Network),
            selectedCategoryId = null,
            saving = false,
            saveError = null,
            onCategoryToggle = {},
            onSaveClick = {},
            onCancelClick = {},
        )
    }
}

@Composable
private fun SetCategorySheetSaveErrorPreviewBody() {
    SetCategorySheetPreviewScaffold {
        val categories = previewCategories()
        SetCategorySheetLayout(
            categoriesState = SetCategoryCategoriesState.Ready(categories),
            selectedCategoryId = categories.first().id,
            saving = false,
            saveError = SetCategoryLoadError.Unknown(),
            onCategoryToggle = {},
            onSaveClick = {},
            onCancelClick = {},
        )
    }
}

@Composable
private fun SetCategorySheetPreviewScaffold(content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
        content()
    }
}

internal fun previewCategories() = listOf(
    SetCategoryChipModel("1", "Time"),
    SetCategoryChipModel("2", "Personality"),
    SetCategoryChipModel("3", "Communication"),
    SetCategoryChipModel("4", "Emotions"),
    SetCategoryChipModel("5", "Nature"),
    SetCategoryChipModel("6", "Travel"),
    SetCategoryChipModel("7", "Food"),
    SetCategoryChipModel("8", "Work"),
)