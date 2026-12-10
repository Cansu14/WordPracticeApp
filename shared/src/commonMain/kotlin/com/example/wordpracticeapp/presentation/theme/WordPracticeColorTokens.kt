package com.example.wordpracticeapp.presentation.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

@Immutable
data class WordPracticeColorTokens(
    val bg: Color,
    val surface: Color,
    val surfaceAlt: Color,
    val border: Color,
    val ringTrack: Color,
    val text1: Color,
    val text2: Color,
    val text3: Color,
    val primary: Color,
    val onPrimary: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val goalBg: Color,
    val goalRing: Color,
    val goalTrack: Color,
    val favorite: Color,
    val success: Color,
    val heroBg: Color,
    val heroText: Color,
    val heroSub: Color,
    val heroChip: Color,
    val heroButton: Color,
    val onHeroButton: Color,
    val invBg: Color,
    val invText: Color,
    val invSub: Color,
    val invButton: Color,
    val invFavorite: Color,
    val sheetScrim: Color,
    val isDark: Boolean,
) {
    fun toMaterialScheme(): ColorScheme {
        val base = if (isDark) darkColorScheme() else lightColorScheme()
        return base.copy(
            primary = primary,
            onPrimary = onPrimary,
            primaryContainer = primaryContainer,
            onPrimaryContainer = onPrimaryContainer,
            secondary = heroButton,
            onSecondary = onHeroButton,
            background = bg,
            onBackground = text1,
            surface = surface,
            onSurface = text1,
            surfaceVariant = surfaceAlt,
            onSurfaceVariant = text2,
            outline = border,
            error = favorite,
        )
    }
}

val LocalWordPracticeColors = androidx.compose.runtime.staticCompositionLocalOf<WordPracticeColorTokens> {
    error("WordPracticeTheme is missing")
}