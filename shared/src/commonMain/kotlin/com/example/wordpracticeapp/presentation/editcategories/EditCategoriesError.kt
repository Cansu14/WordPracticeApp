package com.example.wordpracticeapp.presentation.editcategories

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSubscreenErrorWithBack
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.editCategoriesLoadErrorMessage
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun EditCategoriesError(
    error: WordsLoadError,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    WordPracticeSubscreenErrorWithBack(
        title = strings.wordsEditCategoriesLabel,
        message = strings.editCategoriesLoadErrorMessage(error),
        titleStyle = WordPracticeTypography.loginTitle,
        headerTop = WordPracticeDimens.editCategoriesHeaderTop,
        onBackClick = onBackClick,
        modifier = modifier,
    )
}

@Preview(
    name = "Edit categories error — light",
    widthDp = EDIT_CATEGORIES_PREVIEW_WIDTH_DP,
    heightDp = EDIT_CATEGORIES_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = 0xFFFFF7F2,
)
@Composable
private fun EditCategoriesErrorPreviewLight() {
    EditCategoriesPreviewTheme(dark = false) {
        EditCategoriesError(error = WordsLoadError.Unknown(), onBackClick = {})
    }
}

@Preview(
    name = "Edit categories error — dark",
    widthDp = EDIT_CATEGORIES_PREVIEW_WIDTH_DP,
    heightDp = EDIT_CATEGORIES_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = 0xFF1B1426,
)
@Composable
private fun EditCategoriesErrorPreviewDark() {
    EditCategoriesPreviewTheme(dark = true) {
        EditCategoriesError(error = WordsLoadError.Unknown(), onBackClick = {})
    }
}
