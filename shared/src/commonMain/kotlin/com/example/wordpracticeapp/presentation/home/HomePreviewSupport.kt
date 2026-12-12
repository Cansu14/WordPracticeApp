package com.example.wordpracticeapp.presentation.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.i18n.LocalUiLanguage
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

internal const val HOME_PREVIEW_WIDTH_DP = 390
internal const val HOME_PREVIEW_HEIGHT_DP = 844

@Composable
internal fun HomePreviewTheme(
    dark: Boolean,
    uiLanguage: UiLanguage = UiLanguage.English,
    content: @Composable () -> Unit,
) {
    WordPracticeTheme(
        appearance = if (dark) AppearanceMode.Dark else AppearanceMode.Light,
    ) {
        CompositionLocalProvider(
            LocalUiLanguage provides uiLanguage,
            LocalUiStrings provides uiStrings(uiLanguage),
            content = content,
        )
    }
}