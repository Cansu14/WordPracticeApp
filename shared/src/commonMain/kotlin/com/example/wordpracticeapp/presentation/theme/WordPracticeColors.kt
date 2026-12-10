package com.example.wordpracticeapp.presentation.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class WordPracticeColorTokens(
    val page: Color,
    val card: Color,
    val ink: Color,
    val ink2: Color,
    val accent: Color,
    val accentText: Color,
    val onAccent: Color,
    val outline: Color,
    val danger: Color,
    val isDark: Boolean,
) {
    fun toMaterialScheme(): ColorScheme {
        val base = if (isDark) darkColorScheme() else lightColorScheme()
        return base.copy(
            primary = accent,
            onPrimary = onAccent,
            secondary = accentText,
            onSecondary = onAccent,
            background = page,
            onBackground = ink,
            surface = page,
            onSurface = ink,
            surfaceVariant = card,
            onSurfaceVariant = ink2,
            outline = outline,
            error = danger,
        )
    }
}

object WordPracticeColors {
    val accent: Color = Color(0xFF3D6BF5)

    val light: WordPracticeColorTokens = WordPracticeColorTokens(
        page = Color(0xFFF6F7FB),
        card = Color(0xFFFFFFFF),
        ink = Color(0xFF12131A),
        ink2 = Color(0xFF5C6070),
        accent = accent,
        accentText = accent,
        onAccent = Color(0xFFFFFFFF),
        outline = Color(0xFFE2E5EE),
        danger = Color(0xFFD23B3B),
        isDark = false,
    )

    val dark: WordPracticeColorTokens = WordPracticeColorTokens(
        page = Color(0xFF0E1016),
        card = Color(0xFF181B24),
        ink = Color(0xFFF2F3F7),
        ink2 = Color(0xFFA8ADBD),
        accent = accent,
        accentText = Color(0xFF8FAEFF),
        onAccent = Color(0xFF0E1016),
        outline = Color(0xFF2A2F3D),
        danger = Color(0xFFFF6B6B),
        isDark = true,
    )
}

val LocalWordPracticeColors = staticCompositionLocalOf<WordPracticeColorTokens> {
    error("WordPracticeTheme is missing")
}