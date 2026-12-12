package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun WordPracticeAddCategoryChip(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val accent = colors.onPrimaryContainer
    val pillShape = RoundedCornerShape(WordPracticeRadii.chip)
    val interactionSource = remember { MutableInteractionSource() }
    val borderWidth = WordPracticeDimens.addCategoryChipBorderWidth
    val dashPattern = floatArrayOf(8f, 6f)
    Box(
        modifier = modifier
            .heightIn(min = WordPracticeDimens.touchMin)
            .height(WordPracticeDimens.touchMin),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            modifier = Modifier
                .height(WordPracticeDimens.chipHeight)
                .clip(pillShape)
                .background(colors.surface)
                .drawBehind {
                    val strokeWidth = borderWidth.toPx()
                    drawRoundRect(
                        color = accent,
                        style = Stroke(
                            width = strokeWidth,
                            pathEffect = PathEffect.dashPathEffect(dashPattern, 0f),
                        ),
                        cornerRadius = CornerRadius(WordPracticeRadii.chip.toPx()),
                    )
                }
                .wordPracticePressScale(interactionSource)
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    role = Role.Button,
                    onClick = onClick,
                )
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            WordPracticePlusIcon(
                tint = accent,
                modifier = Modifier.size(16.dp),
                emphasized = true,
            )
            Text(
                text = label,
                modifier = Modifier.padding(start = WordPracticeSpacing.space1),
                style = WordPracticeTypography.addCategoryChipLabel,
                color = accent,
            )
        }
    }
}