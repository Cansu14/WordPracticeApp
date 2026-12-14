package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.profileCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun WordPracticeProfileTotalWordsCardLoading(
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = WordPracticeDimens.profileLoadingTotalWordsMinHeight)
            .profileCard()
            .clip(shape)
            .background(colors.goalBg)
            .padding(WordPracticeDimens.profileTotalWordsCardPadding),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(WordPracticeDimens.profileTotalWordsContentGap),
    ) {
        WordPracticeShimmerBone(
            modifier = Modifier.size(WordPracticeDimens.profileStatIconContainer),
            shape = CircleShape,
        )
        Column(verticalArrangement = Arrangement.spacedBy(WordPracticeDimens.profileTotalWordsLabelToValueGap)) {
            WordPracticeShimmerBone(
                modifier = Modifier
                    .width(WordPracticeDimens.homeLoadingPracticeTitleWidth)
                    .height(WordPracticeDimens.homeLoadingBoneHeightSm),
            )
            WordPracticeShimmerBone(
                modifier = Modifier
                    .width(WordPracticeDimens.homeLoadingSectionTitleWidth)
                    .height(WordPracticeDimens.homeLoadingBoneHeightLg),
            )
        }
    }
}