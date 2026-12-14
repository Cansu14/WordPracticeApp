package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp

@Composable
fun WordPracticeShimmerLineLoading(
    width: Dp,
    height: Dp,
    modifier: Modifier = Modifier,
) {
    WordPracticeShimmerBone(
        modifier = modifier
            .width(width)
            .height(height),
    )
}