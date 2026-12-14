package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing

@Composable
fun WordPracticeSegmentedPreferenceLoading(
    modifier: Modifier = Modifier,
    labelWidth: Dp = WordPracticeDimens.profileLoadingPreferenceLabelWidth,
    segmentHeight: Dp = WordPracticeDimens.profileThemeSegmentedHeight,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
    ) {
        WordPracticeShimmerBone(
            modifier = Modifier
                .width(labelWidth)
                .height(WordPracticeDimens.homeLoadingBoneHeightSm),
        )
        WordPracticeShimmerBone(
            modifier = Modifier
                .fillMaxWidth()
                .height(segmentHeight),
            shape = RoundedCornerShape(WordPracticeRadii.pill),
        )
    }
}