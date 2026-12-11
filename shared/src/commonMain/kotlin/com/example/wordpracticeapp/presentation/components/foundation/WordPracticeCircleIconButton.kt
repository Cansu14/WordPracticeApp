package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens

/**
 * Circular icon control — configurable fill, optional border/shadow via [containerModifier].
 * [content] supplies the icon (or loading indicator) at the caller’s tint/size.
 */
@Composable
fun WordPracticeCircleIconButton(
    contentDescription: String,
    onClick: () -> Unit,
    containerColor: Color,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    touchSize: Dp = WordPracticeDimens.touchMin,
    circleSize: Dp = WordPracticeDimens.circleIconButtonSize,
    borderColor: Color? = null,
    containerModifier: Modifier = Modifier,
    usePressScale: Boolean = true,
    content: @Composable () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    Box(
        modifier = modifier
            .size(touchSize)
            .semantics { this.contentDescription = contentDescription },
        contentAlignment = Alignment.Center,
    ) {
        val circleModifier = Modifier
            .size(circleSize)
            .then(containerModifier)
            .clip(CircleShape)
            .background(containerColor, CircleShape)
            .then(
                if (borderColor != null) {
                    Modifier.border(
                        width = WordPracticeDimens.fieldBorderWidth,
                        color = borderColor,
                        shape = CircleShape,
                    )
                } else {
                    Modifier
                },
            )
        Box(
            modifier = circleModifier
                .then(
                    if (usePressScale) {
                        Modifier.wordPracticePressScale(interactionSource)
                    } else {
                        Modifier
                    },
                )
                .then(
                    if (usePressScale) {
                        Modifier.clickable(
                            interactionSource = interactionSource,
                            indication = null,
                            enabled = enabled,
                            role = Role.Button,
                            onClick = onClick,
                        )
                    } else {
                        Modifier.clickable(
                            enabled = enabled,
                            role = Role.Button,
                            onClick = onClick,
                        )
                    },
                ),
            contentAlignment = Alignment.Center,
        ) {
            content()
        }
    }
}