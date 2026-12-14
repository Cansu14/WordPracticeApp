package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens

@Composable
fun WordPracticeScreenTitleLoading(
    width: Dp,
    modifier: Modifier = Modifier,
    height: Dp = WordPracticeDimens.homeLoadingBoneHeightLg,
) {
    WordPracticeShimmerLineLoading(
        width = width,
        height = height,
        modifier = modifier,
    )
}

@Composable
fun WordPracticeScreenSubtitleLoading(
    width: Dp,
    modifier: Modifier = Modifier,
    height: Dp = WordPracticeDimens.homeLoadingBoneHeightMd,
) {
    WordPracticeShimmerLineLoading(
        width = width,
        height = height,
        modifier = modifier,
    )
}

@Composable
fun WordPracticeCenteredScreenTitleLoading(
    width: Dp,
    modifier: Modifier = Modifier,
    height: Dp = WordPracticeDimens.homeLoadingBoneHeightLg,
) {
    Box(
        modifier = modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center,
    ) {
        WordPracticeShimmerLineLoading(width = width, height = height)
    }
}