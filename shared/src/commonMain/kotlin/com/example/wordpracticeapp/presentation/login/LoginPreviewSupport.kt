package com.example.wordpracticeapp.presentation.login

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.i18n.LocalUiLanguage
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

internal const val LOGIN_PREVIEW_WIDTH_DP = 390
internal const val LOGIN_PREVIEW_HEIGHT_DP = 844

@Composable
internal fun LoginPreviewTheme(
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