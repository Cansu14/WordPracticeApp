package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens

@Composable
fun WordPracticeLoadingSectionBlock(
    titleBoneWidth: Dp,
    titleToContentGap: Dp,
    modifier: Modifier = Modifier,
    titleBoneHeight: Dp = WordPracticeDimens.homeLoadingBoneHeightMd,
    content: @Composable () -> Unit,
) {
    Column(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(WordPracticeDimens.touchMin),
            contentAlignment = Alignment.CenterStart,
        ) {
            WordPracticeShimmerLineLoading(
                width = titleBoneWidth,
                height = titleBoneHeight,
            )
        }
        Column(modifier = Modifier.padding(top = titleToContentGap)) {
            content()
        }
    }
}