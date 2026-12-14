package com.example.wordpracticeapp.presentation.profile.composable

import com.example.wordpracticeapp.domain.appearance.AppearanceMode

internal fun AppearanceMode.toSegmentIndex(): Int = when (this) {
    AppearanceMode.Light -> 0
    AppearanceMode.Dark -> 1
    AppearanceMode.System -> 2
}

internal fun appearanceModeForSegmentIndex(index: Int): AppearanceMode = when (index) {
    0 -> AppearanceMode.Light
    1 -> AppearanceMode.Dark
    else -> AppearanceMode.System
}