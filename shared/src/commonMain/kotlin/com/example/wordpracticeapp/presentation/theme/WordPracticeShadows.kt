package com.example.wordpracticeapp.presentation.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp

object WordPracticeShadows {
    /** Text fields / search pill — design token `--shsearch`. */
    @Composable
    fun Modifier.searchField(): Modifier {
        val colors = WordPracticeTheme.colors
        val shape = RoundedCornerShape(WordPracticeRadii.pill)
        return if (colors.isDark) {
            shadow(
                elevation = 4.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.text1.copy(alpha = 0.25f),
                spotColor = colors.text1.copy(alpha = 0.25f),
            )
        } else {
            shadow(
                elevation = 4.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.primary.copy(alpha = 0.10f),
                spotColor = colors.primary.copy(alpha = 0.10f),
            )
        }
    }

    @Composable
    fun Modifier.butterButton(): Modifier {
        val colors = WordPracticeTheme.colors
        val shape = RoundedCornerShape(WordPracticeRadii.xl)
        return if (colors.isDark) {
            shadow(
                elevation = 8.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.text1.copy(alpha = 0.5f),
                spotColor = colors.text1.copy(alpha = 0.5f),
            )
        } else {
            shadow(
                elevation = 8.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.primary.copy(alpha = 0.28f),
                spotColor = colors.primary.copy(alpha = 0.28f),
            )
        }
    }

    @Composable
    fun Modifier.fabButton(): Modifier = butterButton()

    @Composable
    fun Modifier.heroCard(): Modifier {
        val colors = WordPracticeTheme.colors
        val shape = RoundedCornerShape(WordPracticeRadii.xl)
        return if (colors.isDark) {
            shadow(
                elevation = 0.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.heroChip,
                spotColor = colors.heroChip,
            )
        } else {
            shadow(
                elevation = 10.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.primary.copy(alpha = 0.25f),
                spotColor = colors.primary.copy(alpha = 0.25f),
            )
        }
    }

    @Composable
    fun Modifier.softCard(): Modifier {
        val colors = WordPracticeTheme.colors
        val shape = RoundedCornerShape(WordPracticeRadii.xl)
        return if (colors.isDark) {
            shadow(
                elevation = 6.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.text1.copy(alpha = 0.30f),
                spotColor = colors.text1.copy(alpha = 0.30f),
            )
        } else {
            shadow(
                elevation = 6.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.primary.copy(alpha = 0.14f),
                spotColor = colors.primary.copy(alpha = 0.14f),
            )
        }
    }

    @Composable
    fun Modifier.wordCard(): Modifier {
        val colors = WordPracticeTheme.colors
        val shape = RoundedCornerShape(WordPracticeRadii.wordCard)
        return if (colors.isDark) {
            shadow(
                elevation = 6.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.text1.copy(alpha = 0.40f),
                spotColor = colors.text1.copy(alpha = 0.40f),
            )
        } else {
            shadow(
                elevation = 6.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.invBg.copy(alpha = 0.16f),
                spotColor = colors.invBg.copy(alpha = 0.16f),
            )
        }
    }

    @Composable
    fun Modifier.bottomNavBar(): Modifier {
        val colors = WordPracticeTheme.colors
        val shape = RoundedCornerShape(WordPracticeRadii.tabBar)
        return if (colors.isDark) {
            shadow(
                elevation = 10.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.text1.copy(alpha = 0.45f),
                spotColor = colors.text1.copy(alpha = 0.45f),
            )
        } else {
            shadow(
                elevation = 10.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.primary.copy(alpha = 0.18f),
                spotColor = colors.primary.copy(alpha = 0.18f),
            )
        }
    }

    @Composable
    fun Modifier.chipIconButton(): Modifier {
        val colors = WordPracticeTheme.colors
        val shape = RoundedCornerShape(17.dp)
        return if (colors.isDark) {
            shadow(
                elevation = 3.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.invBg.copy(alpha = 0.22f),
                spotColor = colors.invBg.copy(alpha = 0.22f),
            )
        } else {
            shadow(
                elevation = 3.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.invBg.copy(alpha = 0.22f),
                spotColor = colors.invBg.copy(alpha = 0.22f),
            )
        }
    }

    @Composable
    fun Modifier.wotdHeroButton(): Modifier {
        val colors = WordPracticeTheme.colors
        val shape = RoundedCornerShape(WordPracticeRadii.lg)
        return shadow(
            elevation = 6.dp,
            shape = shape,
            clip = false,
            ambientColor = colors.invBg.copy(alpha = 0.25f),
            spotColor = colors.invBg.copy(alpha = 0.25f),
        )
    }
}