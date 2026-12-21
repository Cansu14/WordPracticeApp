package com.example.wordpracticeapp.presentation.addword

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSubscreenErrorWithBack
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.i18n.wordsLoadErrorMessage
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun AddWordError(
    error: WordsLoadError,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    WordPracticeSubscreenErrorWithBack(
        title = strings.addWordScreenTitle,
        message = strings.wordsLoadErrorMessage(error),
        titleStyle = WordPracticeTypography.loginTitle,
        headerTop = WordPracticeDimens.addWordHeaderTop,
        onBackClick = onBackClick,
        modifier = modifier,
    )
}

@Preview(
    name = "Add word error — light",
    widthDp = 390,
    heightDp = 844,
    showBackground = true,
    backgroundColor = 0xFFFFF7F2,
)
@Composable
private fun AddWordErrorPreviewLight() {
    WordPracticeTheme {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            AddWordError(error = WordsLoadError.Unknown(), onBackClick = {})
        }
    }
}
