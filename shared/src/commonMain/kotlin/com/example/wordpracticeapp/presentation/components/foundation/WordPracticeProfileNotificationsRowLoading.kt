package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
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
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun WordPracticeProfileNotificationsRowLoading(
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(colors.surface, shape)
            .border(
                width = WordPracticeDimens.fieldBorderWidth,
                color = colors.border,
                shape = shape,
            )
            .padding(
                horizontal = WordPracticeDimens.profileNotificationsCardPaddingHorizontal,
                vertical = WordPracticeDimens.profileNotificationsCardPaddingVertical,
            ),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            WordPracticeShimmerBone(
                modifier = Modifier.size(WordPracticeDimens.profileNotificationsIconContainer),
                shape = CircleShape,
            )
            WordPracticeShimmerBone(
                modifier = Modifier
                    .width(WordPracticeDimens.homeLoadingPracticeSubtitleWidth)
                    .height(WordPracticeDimens.homeLoadingBoneHeightSm),
            )
        }
        WordPracticeShimmerBone(
            modifier = Modifier
                .width(WordPracticeDimens.profileLoadingSwitchWidth)
                .height(WordPracticeDimens.profileLoadingSwitchHeight),
            shape = RoundedCornerShape(WordPracticeRadii.pill),
        )
    }
}