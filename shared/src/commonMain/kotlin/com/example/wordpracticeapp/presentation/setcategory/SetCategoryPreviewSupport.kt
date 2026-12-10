package com.example.wordpracticeapp.presentation.setcategory

import androidx.compose.runtime.Composable
import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

internal const val SET_CATEGORY_PREVIEW_WIDTH_DP = 390
internal const val SET_CATEGORY_PREVIEW_HEIGHT_DP = 320

@Composable
internal fun SetCategoryPreviewTheme(
    dark: Boolean,
    content: @Composable () -> Unit,
) {
    WordPracticeTheme(
        appearance = if (dark) AppearanceMode.Dark else AppearanceMode.Light,
        content = content,
    )
}