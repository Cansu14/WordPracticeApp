package com.example.wordpracticeapp.presentation.profile.composable

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.i18n.LocalUiLanguage
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.root.AppearanceSelection
import com.example.wordpracticeapp.presentation.root.LocalAppearanceSelection
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
internal fun ProfilePreviewTheme(
    dark: Boolean,
    uiLanguage: UiLanguage = UiLanguage.English,
    content: @Composable () -> Unit,
) {
    val appearance = if (dark) AppearanceMode.Dark else AppearanceMode.Light
    WordPracticeTheme(appearance = appearance) {
        CompositionLocalProvider(
            LocalAppearanceSelection provides AppearanceSelection(
                mode = appearance,
                onSelect = {},
            ),
            LocalUiLanguage provides uiLanguage,
            LocalUiStrings provides uiStrings(uiLanguage),
        ) {
            content()
        }
    }
}