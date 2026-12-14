package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii

@Composable
fun WordPracticeShimmerChipLoading(
    width: Dp,
    modifier: Modifier = Modifier,
) {
    WordPracticeShimmerBone(
        modifier = modifier
            .width(width)
            .height(WordPracticeDimens.chipHeight),
        shape = RoundedCornerShape(WordPracticeRadii.chip),
    )
}