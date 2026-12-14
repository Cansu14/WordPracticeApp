package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.profilePracticeResultsCardShadow
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun WordPracticeProfilePracticeResultsCardLoading(
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = WordPracticeSpacing.space1)
            .profilePracticeResultsCardShadow(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape)
                .background(colors.surface, shape)
                .border(
                    width = WordPracticeDimens.fieldBorderWidth,
                    color = colors.border,
                    shape = shape,
                )
                .padding(WordPracticeDimens.profileCardPadding),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                WordPracticeShimmerBone(
                    modifier = Modifier
                        .width(WordPracticeDimens.homeLoadingPracticeTitleWidth)
                        .height(WordPracticeDimens.homeLoadingBoneHeightMd),
                )
                WordPracticeShimmerBone(
                    modifier = Modifier
                        .width(WordPracticeDimens.homeLoadingWotdEyebrowWidth)
                        .height(WordPracticeDimens.homeLoadingBoneHeightSm),
                )
            }
            WordPracticeShimmerBone(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(WordPracticeDimens.profilePracticeBarHeight),
                shape = RoundedCornerShape(WordPracticeRadii.pill),
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom,
            ) {
                WordPracticeShimmerLineLoading(
                    width = WordPracticeDimens.profileLoadingPracticeStatLineWidth,
                    height = WordPracticeDimens.homeLoadingBoneHeightMd,
                )
                WordPracticeShimmerLineLoading(
                    width = WordPracticeDimens.profileLoadingPracticeStatLineWidth,
                    height = WordPracticeDimens.homeLoadingBoneHeightMd,
                )
            }
        }
    }
}