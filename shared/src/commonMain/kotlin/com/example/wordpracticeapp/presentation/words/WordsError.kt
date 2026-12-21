package com.example.wordpracticeapp.presentation.words

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTabErrorScreen
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.wordsLoadErrorMessage
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun WordsError(
    error: WordsLoadError,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    WordPracticeMainTabErrorScreen(
        title = strings.wordsScreenTitle,
        message = strings.wordsLoadErrorMessage(error),
        titleStyle = WordPracticeTypography.wordsScreenTitle,
        headerTop = WordPracticeDimens.wordsHeaderTop,
        modifier = modifier,
    )
}

@Preview(
    name = "Words error — light",
    widthDp = WORDS_PREVIEW_WIDTH_DP,
    heightDp = WORDS_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = 0xFFFFF7F2,
)
@Composable
internal fun WordsErrorPreviewLight() {
    WordsPreviewTheme(dark = false) {
        WordsError(error = WordsLoadError.Unknown())
    }
}

@Preview(
    name = "Words error — dark",
    widthDp = WORDS_PREVIEW_WIDTH_DP,
    heightDp = WORDS_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = 0xFF1B1426,
)
@Composable
internal fun WordsErrorPreviewDark() {
    WordsPreviewTheme(dark = true) {
        WordsError(error = WordsLoadError.Unknown())
    }
}
