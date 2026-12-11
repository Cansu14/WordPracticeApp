package com.example.wordpracticeapp.presentation.editcategories

import androidx.compose.runtime.Composable
import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

internal const val EDIT_CATEGORIES_PREVIEW_WIDTH_DP = 390
internal const val EDIT_CATEGORIES_PREVIEW_HEIGHT_DP = 844

@Composable
internal fun EditCategoriesPreviewTheme(
    dark: Boolean,
    content: @Composable () -> Unit,
) {
    val appearance = if (dark) AppearanceMode.Dark else AppearanceMode.Light
    WordPracticeTheme(appearance = appearance) {
        androidx.compose.runtime.CompositionLocalProvider(
            LocalUiStrings provides uiStrings(UiLanguage.English),
        ) {
            content()
        }
    }
}