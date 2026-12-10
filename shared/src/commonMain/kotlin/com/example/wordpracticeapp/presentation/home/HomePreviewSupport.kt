package com.example.wordpracticeapp.presentation.home

import androidx.compose.runtime.Composable
import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

internal const val HOME_PREVIEW_WIDTH_DP = 390
internal const val HOME_PREVIEW_HEIGHT_DP = 844

@Composable
internal fun HomePreviewTheme(
    dark: Boolean,
    content: @Composable () -> Unit,
) {
    WordPracticeTheme(
        appearance = if (dark) AppearanceMode.Dark else AppearanceMode.Light,
        content = content,
    )
}