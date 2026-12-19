package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing

@Composable
fun WordPracticeProfileHeaderRowLoading(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space4),
    ) {
        WordPracticeShimmerBone(
            modifier = Modifier.size(WordPracticeDimens.profileAvatarSize),
            shape = CircleShape,
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
            ) {
                WordPracticeShimmerBone(
                    modifier = Modifier
                        .width(WordPracticeDimens.profileLoadingDisplayNameWidth)
                        .height(WordPracticeDimens.homeLoadingBoneHeightLg),
                )
                WordPracticeShimmerBone(
                    modifier = Modifier.size(WordPracticeDimens.profileEditNameCircleSize),
                    shape = CircleShape,
                )
            }
            WordPracticeShimmerBone(
                modifier = Modifier
                    .width(WordPracticeDimens.profileLoadingEmailWidth)
                    .height(WordPracticeDimens.homeLoadingBoneHeightSm),
            )
        }
    }
}