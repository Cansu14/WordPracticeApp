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
}