package com.example.wordpracticeapp.presentation.words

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
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeBottomNav
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeUnknownErrorContent
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.wordsLoadErrorMessage
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun WordsError(
    error: WordsLoadError,
    onBottomTabSelected: (WordPracticeMainTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg),
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(
                    top = WordPracticeDimens.wordsHeaderTop,
                    start = WordPracticeDimens.screenHorizontal,
                    end = WordPracticeDimens.screenHorizontal,
                ),
        ) {
            Text(
                text = strings.wordsScreenTitle,
                style = WordPracticeTypography.wordsScreenTitle,
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                WordPracticeUnknownErrorContent(
                    message = strings.wordsLoadErrorMessage(error),
                )
            }
        }
        WordPracticeBottomNav(
            selectedTab = WordPracticeMainTab.Words,
            onTabSelected = onBottomTabSelected,
        )
    }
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
        WordsError(error = WordsLoadError.Unknown(), onBottomTabSelected = {})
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
        WordsError(error = WordsLoadError.Unknown(), onBottomTabSelected = {})
    }
}