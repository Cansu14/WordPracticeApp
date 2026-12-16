package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeColorTokens
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeOpacities
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

/** Unselected category chip label contrast (selected chips always use on-primary). */
enum class WordPracticeCategoryChipLabelTone {
    /** Words filter chips — softer secondary text. */
    Muted,

    /** Add word category picker — primary text for readability on cream bg. */
    Prominent,
}

@Composable
fun WordPracticeCategoryChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    unselectedLabelTone: WordPracticeCategoryChipLabelTone = WordPracticeCategoryChipLabelTone.Muted,
    contentHorizontalPadding: Dp = WordPracticeSpacing.space4,
    selectedLabelStyle: TextStyle? = null,
    unselectedLabelStyle: TextStyle? = null,
) {
    val colors = WordPracticeTheme.colors
    val unselectedLabelColor = unselectedCategoryChipLabelColor(
        colors = colors,
        tone = unselectedLabelTone,
    )
    val pillShape = RoundedCornerShape(WordPracticeRadii.chip)
    val interactionSource = remember { MutableInteractionSource() }
    Box(
        modifier = modifier
            .heightIn(min = WordPracticeDimens.touchMin)
            .height(WordPracticeDimens.touchMin),
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .height(WordPracticeDimens.chipHeight)
                .clip(pillShape)
                .then(
                    if (selected) {
                        Modifier.background(colors.primary)
                    } else {
                        Modifier
                            .background(colors.surface)
                            .border(
                                width = WordPracticeDimens.fieldBorderWidth,
                                color = colors.border,
                                shape = pillShape,
                            )
                    },
                )
                .wordPracticePressScale(interactionSource)
                .semantics { this.selected = selected }
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    role = Role.Button,
                    onClick = onClick,
                )
                .padding(horizontal = contentHorizontalPadding),
            contentAlignment = Alignment.Center,
        ) {
            val resolvedSelectedStyle =
                selectedLabelStyle ?: WordPracticeTypography.categoryChipSelected
            val resolvedUnselectedStyle =
                unselectedLabelStyle ?: WordPracticeTypography.categoryChipDefault
            Text(
                text = label,
                style = if (selected) resolvedSelectedStyle else resolvedUnselectedStyle,
                color = if (selected) colors.onPrimary else unselectedLabelColor,
            )
        }
    }
}

private fun unselectedCategoryChipLabelColor(
    colors: WordPracticeColorTokens,
    tone: WordPracticeCategoryChipLabelTone,
): Color = when (tone) {
    WordPracticeCategoryChipLabelTone.Muted ->
        colors.text2.copy(alpha = WordPracticeOpacities.categoryChipUnselectedLabel)

    WordPracticeCategoryChipLabelTone.Prominent -> colors.text1
}