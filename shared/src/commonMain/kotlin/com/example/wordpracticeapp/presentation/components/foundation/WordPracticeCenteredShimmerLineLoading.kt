package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens

@Composable
fun WordPracticeCenteredShimmerLineLoading(
    width: Dp,
    height: Dp,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = WordPracticeDimens.touchMin),
        contentAlignment = Alignment.Center,
    ) {
        WordPracticeShimmerLineLoading(width = width, height = height)
    }
}