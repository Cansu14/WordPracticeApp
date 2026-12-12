package com.example.wordpracticeapp.presentation.addword

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticePrimaryButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBackButton
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.editCategoriesLoadErrorMessage
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun AddWordError(
    error: WordsLoadError,
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val horizontal = WordPracticeDimens.screenHorizontal
    val headerTop = WordPracticeDimens.addWordHeaderTop
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg),
    ) {
        WordPracticeScreenBackButton(
            contentDescription = strings.navigateBackContentDescription,
            onClick = onBackClick,
            modifier = Modifier.padding(horizontal = horizontal).padding(top = headerTop),
        )
        Text(
            text = strings.addWordScreenTitle,
            modifier = Modifier.padding(horizontal = horizontal).padding(top = WordPracticeSpacing.space4),
            style = WordPracticeTypography.loginTitle,
        )
        Text(
            text = strings.editCategoriesLoadErrorMessage(error),
            modifier = Modifier.padding(horizontal = horizontal).padding(top = WordPracticeSpacing.space3),
            style = WordPracticeTypography.loginSubtitle,
            color = colors.text2,
        )
        WordPracticePrimaryButton(
            text = strings.homeRetryLabel,
            onClick = onRetryClick,
            modifier = Modifier.padding(horizontal = horizontal).padding(top = WordPracticeSpacing.space5),
        )
    }
}

@Preview
@Composable
private fun AddWordErrorPreview() {
    WordPracticeTheme {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            AddWordError(
                error = WordsLoadError.Network,
                onBackClick = {},
                onRetryClick = {},
            )
        }
    }
}