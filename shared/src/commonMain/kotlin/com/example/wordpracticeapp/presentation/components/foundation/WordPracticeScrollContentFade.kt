package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens

@Composable
fun WordPracticeScrollContentFade(
    fadeColor: Color,
    modifier: Modifier = Modifier,
    height: Dp = WordPracticeDimens.setCategoryChipsFadeHeight,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        fadeColor.copy(alpha = 0f),
                        fadeColor,
                    ),
                ),
            ),
    )
}