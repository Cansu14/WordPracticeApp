package com.example.wordpracticeapp.presentation.setcategory

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerChipLoading
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryCategoriesState
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun SetCategoryLoading(
    modifier: Modifier = Modifier,
    onSaveClick: () -> Unit = {},
    onCancelClick: () -> Unit = {},
) {
    val colors = WordPracticeTheme.colors
    SetCategorySheetLayout(
        categoriesState = SetCategoryCategoriesState.Loading,
        selectedCategoryId = null,
        saving = false,
        saveError = null,
        onCategoryToggle = {},
        onSaveClick = onSaveClick,
        onCancelClick = onCancelClick,
        modifier = modifier
            .fillMaxWidth()
            .background(colors.surface),
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun SetCategoryChipsLoading(modifier: Modifier = Modifier) {
    FlowRow(
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
        ) {
            WordPracticeShimmerChipLoading(WordPracticeDimens.setCategoryLoadingChipWidthMedium)
            WordPracticeShimmerChipLoading(WordPracticeDimens.setCategoryLoadingChipWidthLong)
            WordPracticeShimmerChipLoading(WordPracticeDimens.setCategoryLoadingChipWidthShort)
            WordPracticeShimmerChipLoading(WordPracticeDimens.setCategoryLoadingChipWidthLong)
            WordPracticeShimmerChipLoading(WordPracticeDimens.setCategoryLoadingChipWidthMedium)
        }
}

@Composable
private fun SetCategoryLoadingPreviewScaffold(content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
        content()
    }
}

@Preview(
    name = "Set category loading — light",
    widthDp = SET_CATEGORY_PREVIEW_WIDTH_DP,
    heightDp = SET_CATEGORY_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = 0xFFFFF7F2,
)
@Composable
internal fun SetCategoryLoadingPreviewLight() {
    SetCategoryPreviewTheme(dark = false) {
        SetCategoryLoadingPreviewScaffold {
            SetCategoryLoading()
        }
    }
}

@Preview(
    name = "Set category loading — dark",
    widthDp = SET_CATEGORY_PREVIEW_WIDTH_DP,
    heightDp = SET_CATEGORY_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = 0xFF1B1426,
)
@Composable
internal fun SetCategoryLoadingPreviewDark() {
    SetCategoryPreviewTheme(dark = true) {
        SetCategoryLoadingPreviewScaffold {
            SetCategoryLoading()
        }
    }
}