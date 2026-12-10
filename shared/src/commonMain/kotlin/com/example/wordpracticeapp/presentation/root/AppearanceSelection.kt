package com.example.wordpracticeapp.presentation.root

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import com.example.wordpracticeapp.domain.appearance.AppearanceMode

@Immutable
class AppearanceSelection(
    val mode: AppearanceMode,
    val onSelect: (AppearanceMode) -> Unit,
)

val LocalAppearanceSelection = staticCompositionLocalOf {
    AppearanceSelection(mode = AppearanceMode.Default, onSelect = {})
}