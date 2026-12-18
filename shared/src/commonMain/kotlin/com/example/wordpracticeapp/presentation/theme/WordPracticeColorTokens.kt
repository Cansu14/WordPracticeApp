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
    /** Soft fill behind wrong/error practice feedback. */
    val favoriteContainer: Color,
    val success: Color,
    /** Soft fill behind correct practice feedback. */
    val successContainer: Color,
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
    /** Log out confirm — icon circle (light pink / darker plum). */
    val profileLogOutDialogIconBackground: Color,
    /** Log out confirm — icon glyph (fixed red across themes). */
    val profileLogOutDialogIconTint: Color,
    /** Log out confirm — primary action fill (fixed across themes). */
    val profileLogOutDialogButtonBackground: Color,
    val profileLogOutDialogButtonLabel: Color,
    val shimmerBase: Color,
    val shimmerHighlight: Color,
    val shimmerOnHeroBase: Color,
    val shimmerOnHeroHighlight: Color,
    val isDark: Boolean,
) {
    val profileAvatarIconTint: Color
        get() = if (isDark) heroText else onPrimary

    val profileTotalWordsIconTint: Color
        get() = if (isDark) goalBg else onPrimary

    val profileNotificationsIconTint: Color
        get() = if (isDark) heroText else primary

    fun themeSegmentIconTint(selected: Boolean): Color =
        if (selected) onPrimary else text2

    val wordsSearchFieldBackground: Color
        get() = if (isDark) surfaceAlt else surface

    /** Practice hero — opaque purple “Filter cards” pill (light chip is a step lighter than dark). */
    val practiceHeroFilterButtonBackground: Color
        get() = heroChip

    /** Practice hero stack — front flashcard matches dark cream card in every theme. */
    val practiceHeroStackFrontCardBackground: Color
        get() = WordPracticeColors.dark.invBg

    val practiceHeroStackFrontCardBorderColor: Color
        get() = WordPracticeColors.dark.invSub

    /** Practice hero stack — rearmost card behind yellow (light: mor chip on hero). */
    val practiceHeroStackBackCardBackground: Color
        get() = heroChip

    val practiceHeroStackBackCardBorderColor: Color
        get() = heroText.copy(alpha = WordPracticeOpacities.practiceHeroStackBackCardBorder)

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