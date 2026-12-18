package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeOpacities
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.butterButton
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun WordPracticeButterButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false,
    showLeadingPlus: Boolean = false,
    leadingIcon: (@Composable (Color) -> Unit)? = null,
    trailingIcon: (@Composable (Color) -> Unit)? = null,
    labelStyle: TextStyle? = null,
    prominentShadow: Boolean = false,
    showShadow: Boolean = true,
) {
    val colors = WordPracticeTheme.colors
    val interactionSource = remember { MutableInteractionSource() }
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    val interactive = enabled && !loading
    val background = if (interactive) colors.heroButton else colors.surfaceAlt
    val contentColor = if (interactive) colors.onHeroButton else colors.text2
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = WordPracticeDimens.touchMin)
            .height(WordPracticeDimens.butterButtonHeight)
            .then(
                if (showShadow) {
                    Modifier.butterButton(prominent = prominentShadow)
                } else {
                    Modifier
                },
            )
            .wordPracticePressScale(interactionSource)
            .alpha(if (interactive) 1f else 0.45f)
            .then(
                if (!colors.isDark && interactive) {
                    Modifier.border(
                        width = WordPracticeDimens.fieldBorderWidth,
                        color = colors.text1.copy(alpha = WordPracticeOpacities.butterButtonPressedOverlay),
                        shape = shape,
                    )
                } else {
                    Modifier
                },
            )
            .background(background, shape)
            .clickable(
                enabled = interactive,
                role = Role.Button,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        if (loading) {
            CircularProgressIndicator(
                modifier = Modifier.size(WordPracticeDimens.loginIconSize),
                color = colors.onHeroButton,
                strokeWidth = WordPracticeDimens.fieldBorderWidth,
            )
        } else {
            Row(
                horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                when {
                    leadingIcon != null -> leadingIcon(contentColor)
                    showLeadingPlus -> WordPracticePlusIcon(
                        tint = contentColor,
                        modifier = Modifier.size(WordPracticeDimens.wordsCategorySettingsIconSize),
                    )
                }
                Text(
                    text = text,
                    style = labelStyle ?: WordPracticeTypography.buttonButter,
                    color = if (labelStyle != null) Color.Unspecified else contentColor,
                )
                trailingIcon?.invoke(contentColor)
            }
        }
    }
}