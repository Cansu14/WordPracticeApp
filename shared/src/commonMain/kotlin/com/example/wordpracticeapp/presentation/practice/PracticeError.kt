package com.example.wordpracticeapp.presentation.practice

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTabErrorScreen
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.practiceLoadErrorMessage
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_HEIGHT_DP
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_WIDTH_DP
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticePreview
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun PracticeError(
    error: WordsLoadError,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    WordPracticeMainTabErrorScreen(
        title = strings.homeNavPracticeLabel,
        message = strings.practiceLoadErrorMessage(error),
        titleStyle = WordPracticeTypography.wordsScreenTitle,
        headerTop = WordPracticeDimens.homeHeaderTop,
        modifier = modifier,
    )
}

@Preview(
    name = "Practice error — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_LIGHT,
)
@Composable
internal fun PracticeErrorPreviewLight() {
    PracticePreviewTheme(dark = false) {
        PracticeError(error = WordsLoadError.Unknown())
    }
}

@Preview(
    name = "Practice error — dark",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_DARK,
)
@Composable
internal fun PracticeErrorPreviewDark() {
    PracticePreviewTheme(dark = true) {
        PracticeError(error = WordsLoadError.Unknown())
    }
}
