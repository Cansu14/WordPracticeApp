package com.example.wordpracticeapp.presentation.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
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
    fun Modifier.butterButton(prominent: Boolean = false): Modifier {
        val colors = WordPracticeTheme.colors
        val shape = RoundedCornerShape(WordPracticeRadii.xl)
        val elevation = if (prominent) 10.dp else 8.dp
        return if (colors.isDark) {
            val alpha = if (prominent) 0.55f else 0.5f
            shadow(
                elevation = elevation,
                shape = shape,
                clip = false,
                ambientColor = colors.text1.copy(alpha = alpha),
                spotColor = colors.text1.copy(alpha = alpha),
            )
        } else {
            // Design `--shfab`: purple primary glow under butter CTAs (light).
            val alpha = if (prominent) 0.30f else 0.28f
            val lightElevation = if (prominent) 12.dp else 10.dp
            wordPracticeElevationShadow(
                shape = shape,
                elevation = lightElevation,
                alpha = alpha,
                color = colors.primary,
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
    fun Modifier.profileCard(): Modifier {
        val colors = WordPracticeTheme.colors
        val shape = RoundedCornerShape(WordPracticeRadii.xl)
        return if (colors.isDark) {
            shadow(
                elevation = 8.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.text1.copy(alpha = WordPracticeOpacities.profileCardShadow),
                spotColor = colors.text1.copy(alpha = WordPracticeOpacities.profileCardShadow),
            )
        } else {
            wordPracticeElevationShadow(
                shape = shape,
                elevation = 12.dp,
                alpha = WordPracticeOpacities.profileCardShadow,
                color = colors.primary,
            )
        }
    }

    /** Profile theme picker track — soft shadow outside the white pill (light: grape). */
    @Composable
    fun Modifier.profileThemePickerTrackShadow(): Modifier {
        val colors = WordPracticeTheme.colors
        val shape = RoundedCornerShape(WordPracticeRadii.pill)
        return if (colors.isDark) {
            shadow(
                elevation = 6.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.text1.copy(alpha = 0.22f),
                spotColor = colors.text1.copy(alpha = 0.22f),
            )
        } else {
            wordPracticeElevationShadow(
                shape = shape,
                elevation = 10.dp,
                alpha = 0.18f,
                color = colors.primary,
            )
        }
    }

    /** Practice results card shadow — light matches [heroCard] grape glow; dark uses profile elevation. */
    @Composable
    fun Modifier.profilePracticeResultsCardShadow(): Modifier {
        val colors = WordPracticeTheme.colors
        val shape = RoundedCornerShape(WordPracticeRadii.xl)
        return if (colors.isDark) {
            shadow(
                elevation = 8.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.text1.copy(alpha = WordPracticeOpacities.profileCardShadow),
                spotColor = colors.text1.copy(alpha = WordPracticeOpacities.profileCardShadow),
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
    fun Modifier.profileAvatarHalo(): Modifier {
        val colors = WordPracticeTheme.colors
        val shape = androidx.compose.foundation.shape.CircleShape
        return if (colors.isDark) {
            shadow(
                elevation = 6.dp,
                shape = shape,
                clip = false,
                ambientColor = colors.primaryContainer.copy(alpha = WordPracticeOpacities.profileAvatarShadow),
                spotColor = colors.primaryContainer.copy(alpha = WordPracticeOpacities.profileAvatarShadow),
            )
        } else {
            wordPracticeElevationShadow(
                shape = shape,
                elevation = 8.dp,
                alpha = WordPracticeOpacities.profileAvatarShadow,
                color = colors.primary,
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
    fun Modifier.screenBackButton(): Modifier {
        val colors = WordPracticeTheme.colors
        val shape = androidx.compose.foundation.shape.CircleShape
        val alpha = if (colors.isDark) 0.32f else 0.26f
        val elevation = if (colors.isDark) 4.dp else 8.dp
        return if (colors.isDark) {
            shadow(
                elevation = elevation,
                shape = shape,
                clip = false,
                ambientColor = colors.text1.copy(alpha = alpha),
                spotColor = colors.text1.copy(alpha = alpha),
            )
        } else {
            wordPracticeElevationShadow(shape = shape, elevation = elevation, alpha = alpha)
        }
    }

    @Composable
    fun Modifier.editCategoriesCard(): Modifier {
        val colors = WordPracticeTheme.colors
        val shape = RoundedCornerShape(WordPracticeRadii.editCategoriesCard)
        val alpha = if (colors.isDark) 0.30f else 0.24f
        val elevation = if (colors.isDark) 6.dp else 10.dp
        return if (colors.isDark) {
            shadow(
                elevation = elevation,
                shape = shape,
                clip = false,
                ambientColor = colors.text1.copy(alpha = alpha),
                spotColor = colors.text1.copy(alpha = alpha),
            )
        } else {
            wordPracticeElevationShadow(shape = shape, elevation = elevation, alpha = alpha)
        }
    }

    fun Modifier.wordPracticeElevationShadow(
        shape: Shape,
        elevation: Dp,
        alpha: Float,
        color: Color? = null,
    ): Modifier = composed {
        val colors = WordPracticeTheme.colors
        val density = LocalDensity.current
        val shadowColor = (color ?: colors.text1).copy(alpha = alpha)
        val elevationPx = with(density) { elevation.toPx() }
        graphicsLayer {
            this.shape = shape
            clip = false
            shadowElevation = elevationPx
            ambientShadowColor = shadowColor
            spotShadowColor = shadowColor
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