package com.example.wordpracticeapp.presentation.practice

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeUnknownErrorContent
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.practiceLoadErrorMessage
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_HEIGHT_DP
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_WIDTH_DP
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.root.screenHeaderTop
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticePreview
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun PracticeError(
    error: WordsLoadError,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg)
            .padding(
                top = screenHeaderTop(WordPracticeDimens.homeHeaderTop),
                start = WordPracticeDimens.screenHorizontal,
                end = WordPracticeDimens.screenHorizontal,
            ),
    ) {
        Text(
            text = strings.homeNavPracticeLabel,
            style = WordPracticeTypography.wordsScreenTitle,
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center,
        ) {
            WordPracticeUnknownErrorContent(
                message = strings.practiceLoadErrorMessage(error),
            )
        }
    }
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