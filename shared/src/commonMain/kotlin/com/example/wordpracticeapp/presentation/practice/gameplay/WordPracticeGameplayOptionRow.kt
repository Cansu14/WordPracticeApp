package com.example.wordpracticeapp.presentation.practice.gameplay

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileCheckIcon
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileCrossIcon
import com.example.wordpracticeapp.presentation.components.foundation.wordPracticePressScale
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

enum class WordPracticeGameplayOptionTone {
    Idle,
    Selected,
    Correct,
    Wrong,
}

@Composable
fun WordPracticeGameplayOptionRow(
    label: String,
    tone: WordPracticeGameplayOptionTone,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    caption: String? = null,
) {
    val colors = WordPracticeTheme.colors
    val interactionSource = remember { MutableInteractionSource() }
    val shape = RoundedCornerShape(WordPracticeRadii.pill)
    val background = when (tone) {
        WordPracticeGameplayOptionTone.Idle -> colors.surfaceAlt
        WordPracticeGameplayOptionTone.Selected -> colors.primaryContainer
        WordPracticeGameplayOptionTone.Correct -> colors.successContainer
        WordPracticeGameplayOptionTone.Wrong -> colors.favoriteContainer
    }
    val borderColor = when (tone) {
        WordPracticeGameplayOptionTone.Idle -> colors.border
        WordPracticeGameplayOptionTone.Selected -> colors.primary
        WordPracticeGameplayOptionTone.Correct -> colors.success
        WordPracticeGameplayOptionTone.Wrong -> colors.favorite
    }
    val labelColor = when (tone) {
        WordPracticeGameplayOptionTone.Idle,
        WordPracticeGameplayOptionTone.Selected,
        -> colors.text1
        WordPracticeGameplayOptionTone.Correct -> colors.success
        WordPracticeGameplayOptionTone.Wrong -> colors.favorite
    }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = WordPracticeDimens.practiceGameplayOptionMinHeight)
            // Draw fill + stroke with shape (no clip) so Idle border/bg stay visible after Check.
            .background(background, shape)
            .border(WordPracticeDimens.fieldBorderWidth, borderColor, shape)
            .then(
                if (enabled) {
                    Modifier
                        .wordPracticePressScale(interactionSource)
                        .clickable(
                            interactionSource = interactionSource,
                            indication = null,
                            role = Role.Button,
                            onClick = onClick,
                        )
                } else {
                    Modifier
                },
            )
            .padding(
                horizontal = WordPracticeSpacing.space4,
                vertical = WordPracticeSpacing.space3,
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Text(
            text = label,
            style = WordPracticeTypography.editCategoriesRowName,
            color = labelColor,
            modifier = Modifier.weight(1f),
        )
        if (caption != null) {
            Text(
                text = caption,
                style = WordPracticeTypography.fieldHint,
                color = labelColor,
            )
        }
        when (tone) {
            WordPracticeGameplayOptionTone.Idle -> {
                BoxRadio(selected = false)
            }
            WordPracticeGameplayOptionTone.Selected -> {
                Box(
                    modifier = Modifier
                        .size(WordPracticeDimens.practiceGameplayOptionIconSize)
                        .clip(CircleShape)
                        .background(colors.primary),
                    contentAlignment = Alignment.Center,
                ) {
                    WordPracticeProfileCheckIcon(
                        tint = colors.onPrimary,
                        modifier = Modifier.size(WordPracticeDimens.filterCardsRadioCheckSize),
                    )
                }
            }
            WordPracticeGameplayOptionTone.Correct -> {
                Box(
                    modifier = Modifier
                        .size(WordPracticeDimens.practiceGameplayOptionIconSize)
                        .clip(CircleShape)
                        .background(colors.success),
                    contentAlignment = Alignment.Center,
                ) {
                    WordPracticeProfileCheckIcon(
                        tint = colors.onPrimary,
                        modifier = Modifier.size(WordPracticeDimens.filterCardsRadioCheckSize),
                    )
                }
            }
            WordPracticeGameplayOptionTone.Wrong -> {
                Box(
                    modifier = Modifier
                        .size(WordPracticeDimens.practiceGameplayOptionIconSize)
                        .clip(CircleShape)
                        .background(colors.favorite),
                    contentAlignment = Alignment.Center,
                ) {
                    WordPracticeProfileCrossIcon(
                        tint = colors.onPrimary,
                        modifier = Modifier.size(WordPracticeDimens.filterCardsRadioCheckSize),
                    )
                }
            }
        }
    }
}

@Composable
private fun BoxRadio(selected: Boolean) {
    val colors = WordPracticeTheme.colors
    Box(
        modifier = Modifier
            .size(WordPracticeDimens.filterCardsRadioSize)
            .clip(CircleShape)
            .border(
                width = WordPracticeDimens.fieldBorderWidth,
                color = if (selected) colors.primary else colors.border,
                shape = CircleShape,
            ),
    )
}

@Preview(name = "Gameplay option rows", showBackground = true, widthDp = 360)
@Composable
private fun WordPracticeGameplayOptionRowPreview() {
    PracticePreviewTheme(dark = false) {
        Column(
            modifier = Modifier.padding(WordPracticeSpacing.space4),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
        ) {
            WordPracticeGameplayOptionRow(
                label = "titiz",
                tone = WordPracticeGameplayOptionTone.Selected,
                onClick = {},
            )
            WordPracticeGameplayOptionRow(
                label = "belagatli",
                tone = WordPracticeGameplayOptionTone.Idle,
                onClick = {},
            )
            WordPracticeGameplayOptionRow(
                label = "titiz",
                tone = WordPracticeGameplayOptionTone.Wrong,
                onClick = {},
                enabled = false,
            )
            WordPracticeGameplayOptionRow(
                label = "belagatli",
                tone = WordPracticeGameplayOptionTone.Correct,
                onClick = {},
                enabled = false,
            )
        }
    }
}
