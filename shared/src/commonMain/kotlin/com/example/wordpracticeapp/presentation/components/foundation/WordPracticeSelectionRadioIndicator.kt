package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun WordPracticeSelectionRadioIndicator(
    selected: Boolean,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val size = WordPracticeDimens.filterCardsRadioSize
    if (selected) {
        Box(
            modifier = modifier
                .size(size)
                .clip(CircleShape)
                .background(colors.primary),
            contentAlignment = Alignment.Center,
        ) {
            WordPracticeProfileCheckIcon(
                tint = colors.onPrimary,
                modifier = Modifier.size(WordPracticeDimens.filterCardsRadioCheckSize),
            )
        }
    } else {
        Box(
            modifier = modifier
                .size(size)
                .clip(CircleShape)
                .border(
                    width = WordPracticeDimens.fieldBorderWidth,
                    color = colors.border,
                    shape = CircleShape,
                ),
        )
    }
}