package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.softCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun WordPracticeHomePracticeSummaryCardLoading(
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .softCard()
            .clip(shape)
            .background(colors.goalBg)
            .padding(WordPracticeDimens.homePracticeCardPadding),
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space5),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        WordPracticeShimmerBone(
            modifier = Modifier.size(WordPracticeDimens.homePracticeRingSize),
            shape = CircleShape,
        )
        Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2)) {
            WordPracticeShimmerBone(
                modifier = Modifier
                    .width(WordPracticeDimens.homeLoadingPracticeTitleWidth)
                    .height(WordPracticeDimens.homeLoadingBoneHeightMd),
            )
            WordPracticeShimmerBone(
                modifier = Modifier
                    .width(WordPracticeDimens.homeLoadingPracticeSubtitleWidth)
                    .height(WordPracticeDimens.homeLoadingBoneHeightSm),
            )
        }
    }
}