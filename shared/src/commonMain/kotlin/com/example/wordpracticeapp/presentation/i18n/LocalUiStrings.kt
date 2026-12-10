package com.example.wordpracticeapp.presentation.i18n

import androidx.compose.runtime.compositionLocalOf
import com.example.wordpracticeapp.domain.language.UiLanguage

val LocalUiLanguage = compositionLocalOf { UiLanguage.English }

val LocalUiStrings = compositionLocalOf { uiStrings(UiLanguage.English) }