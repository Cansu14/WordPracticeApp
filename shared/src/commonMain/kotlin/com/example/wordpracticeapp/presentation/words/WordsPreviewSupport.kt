package com.example.wordpracticeapp.presentation.words

import androidx.compose.runtime.Composable
import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

internal const val WORDS_PREVIEW_WIDTH_DP = 390
internal const val WORDS_PREVIEW_HEIGHT_DP = 844

@Composable
internal fun WordsPreviewTheme(
    dark: Boolean,
    content: @Composable () -> Unit,
) {
    WordPracticeTheme(
        appearance = if (dark) AppearanceMode.Dark else AppearanceMode.Light,
        content = content,
    )
}