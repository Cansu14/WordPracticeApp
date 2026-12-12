package com.example.wordpracticeapp.presentation.editcategories

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticePrimaryButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBackButton
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.editCategoriesLoadErrorMessage
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun EditCategoriesError(
    error: WordsLoadError,
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg)
            .padding(horizontal = WordPracticeDimens.screenHorizontal),
    ) {
        WordPracticeScreenBackButton(
            contentDescription = strings.navigateBackContentDescription,
            onClick = onBackClick,
            modifier = Modifier.padding(top = WordPracticeDimens.editCategoriesHeaderTop),
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = WordPracticeSpacing.space1),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = strings.editCategoriesLoadErrorMessage(error),
                style = WordPracticeTypography.loginSubtitle,
                color = colors.text2,
            )
            WordPracticePrimaryButton(
                text = strings.homeRetryLabel,
                onClick = onRetryClick,
                modifier = Modifier.padding(top = WordPracticeSpacing.space4),
            )
        }
    }
}

@Preview(
    name = "Edit categories error — light",
    widthDp = EDIT_CATEGORIES_PREVIEW_WIDTH_DP,
    heightDp = EDIT_CATEGORIES_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun EditCategoriesErrorPreviewLight() {
    EditCategoriesPreviewTheme(dark = false) {
        EditCategoriesError(
            error = WordsLoadError.Network,
            onBackClick = {},
            onRetryClick = {},
        )
    }
}