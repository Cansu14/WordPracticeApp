package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.runtime.Composable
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