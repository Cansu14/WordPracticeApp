package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii

@Composable
fun WordPracticeButterButtonLoading(
    modifier: Modifier = Modifier,
) {
    WordPracticeShimmerBone(
        modifier = modifier
            .fillMaxWidth()
            .height(WordPracticeDimens.butterButtonHeight),
        shape = RoundedCornerShape(WordPracticeRadii.xl),
    )
}