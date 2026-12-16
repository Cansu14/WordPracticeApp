package com.example.wordpracticeapp.presentation.theme

import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle

internal actual fun TextStyle.withUiTrimPlatformStyle(): TextStyle = copy(
    platformStyle = PlatformTextStyle(includeFontPadding = false),
)