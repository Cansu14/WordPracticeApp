package com.example.wordpracticeapp.presentation.profile.composable

import com.example.wordpracticeapp.domain.language.UiLanguage

internal fun UiLanguage.toSegmentIndex(): Int =
    if (code == UiLanguage.Turkish.code) 1 else 0

internal fun uiLanguageForSegmentIndex(index: Int): UiLanguage =
    if (index == 1) UiLanguage.Turkish else UiLanguage.English