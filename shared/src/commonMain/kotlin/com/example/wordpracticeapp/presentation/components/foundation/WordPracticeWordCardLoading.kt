package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.wordCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

/** Shimmer placeholder matching [WordPracticeWordCard] layout (Home / Words loading). */
@Composable
fun WordPracticeWordCardLoading(
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.wordCard)
    val cardContentMinHeight =
        WordPracticeDimens.homeWordCardMinHeight - WordPracticeDimens.wordCardVerticalPadding * 2
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = WordPracticeDimens.homeWordCardMinHeight)
            .wordCard()
            .clip(shape)
            .background(colors.invBg),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    start = WordPracticeSpacing.space5,
                    end = WordPracticeSpacing.space4,
                    top = WordPracticeDimens.wordCardVerticalPadding,
                    bottom = WordPracticeDimens.wordCardVerticalPadding,
                ),
            horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
            verticalAlignment = Alignment.Top,
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
            ) {
                WordPracticeShimmerBone(
                    modifier = Modifier
                        .width(WordPracticeDimens.wordCardLoadingTermWidth)
                        .height(WordPracticeDimens.homeLoadingBoneHeightMd),
                )
                WordPracticeShimmerBone(
                    modifier = Modifier
                        .width(WordPracticeDimens.wordCardLoadingTranslationWidth)
                        .height(WordPracticeDimens.homeLoadingBoneHeightSm),
                )
            }
            Column(
                horizontalAlignment = Alignment.End,
                modifier = Modifier.height(cardContentMinHeight),
            ) {
                WordPracticeShimmerBone(
                    modifier = Modifier
                        .width(WordPracticeDimens.wordCardLoadingCategoryChipWidth)
                        .height(WordPracticeDimens.wordCardLoadingCategoryChipHeight),
                    shape = RoundedCornerShape(WordPracticeRadii.chip),
                )
                Spacer(modifier = Modifier.weight(1f))
                WordPracticeShimmerBone(
                    modifier = Modifier.size(WordPracticeDimens.wordCardDeleteCircleSize),
                    shape = CircleShape,
                )
            }
        }
    }
}

@Preview(name = "Word card loading", widthDp = 350, showBackground = true)
@Composable
private fun WordPracticeWordCardLoadingPreview() {
    WordPracticeTheme {
        WordPracticeShimmerHost {
            WordPracticeWordCardLoading(
                modifier = Modifier.padding(WordPracticeSpacing.space4),
            )
        }
    }
}