package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.heroCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun WordPracticeSessionHeroCardLoading(
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    val filterShape = RoundedCornerShape(WordPracticeRadii.lg)
    val cardPadding = WordPracticeDimens.practiceHeroCardPadding
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(WordPracticeDimens.practiceHeroCardMinHeight)
            .heroCard()
            .clip(shape)
            .background(colors.heroBg),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(cardPadding),
        ) {
            WordPracticeHeroShimmerBone(
                modifier = Modifier
                    .width(WordPracticeDimens.practiceLoadingHeroEyebrowWidth)
                    .height(WordPracticeDimens.homeLoadingBoneHeightSm),
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                PracticeSessionStackCardsLoading()
            }
            WordPracticeHeroShimmerBone(
                modifier = Modifier
                    .padding(top = WordPracticeDimens.practiceHeroSessionTitleTop)
                    .width(WordPracticeDimens.practiceLoadingHeroSessionTitleWidth)
                    .height(WordPracticeDimens.practiceLoadingHeroSessionTitleHeight),
            )
            WordPracticeHeroShimmerBone(
                modifier = Modifier
                    .padding(top = WordPracticeSpacing.space4)
                    .fillMaxWidth()
                    .height(WordPracticeDimens.primaryButtonHeight),
                shape = filterShape,
            )
        }
    }
}

@Composable
private fun PracticeSessionStackCardsLoading() {
    val cardShape = RoundedCornerShape(WordPracticeDimens.practiceHeroStackCardRadius)
    Box(
        modifier = Modifier.size(
            width = WordPracticeDimens.practiceHeroIllustrationWidth,
            height = WordPracticeDimens.practiceHeroIllustrationHeight,
        ),
        contentAlignment = Alignment.Center,
    ) {
        PracticeStackCardShimmer(
            modifier = Modifier.stackCardShimmerLayer(
                offsetX = WordPracticeDimens.practiceHeroBackCardOffsetX,
                offsetY = WordPracticeDimens.practiceHeroBackCardOffsetY,
                rotationZ = WordPracticeDimens.practiceHeroBackCardRotation,
            ),
            width = WordPracticeDimens.practiceHeroBackCardWidth,
            height = WordPracticeDimens.practiceHeroBackCardHeight,
            shape = cardShape,
        )
        PracticeStackCardShimmer(
            modifier = Modifier.stackCardShimmerLayer(
                offsetX = WordPracticeDimens.practiceHeroMiddleCardOffsetX,
                offsetY = WordPracticeDimens.practiceHeroMiddleCardOffsetY,
                rotationZ = WordPracticeDimens.practiceHeroMiddleCardRotation,
            ),
            width = WordPracticeDimens.practiceHeroMiddleCardWidth,
            height = WordPracticeDimens.practiceHeroMiddleCardHeight,
            shape = cardShape,
        )
        PracticeStackCardShimmer(
            modifier = Modifier.stackCardShimmerLayer(
                offsetX = WordPracticeDimens.practiceHeroFrontCardOffsetX,
                offsetY = WordPracticeDimens.practiceHeroFrontCardOffsetY,
                rotationZ = WordPracticeDimens.practiceHeroFrontCardRotation,
            ),
            width = WordPracticeDimens.practiceHeroFrontCardWidth,
            height = WordPracticeDimens.practiceHeroFrontCardHeight,
            shape = cardShape,
        )
    }
}

@Composable
private fun PracticeStackCardShimmer(
    width: Dp,
    height: Dp,
    shape: RoundedCornerShape,
    modifier: Modifier = Modifier,
) {
    WordPracticeHeroShimmerBone(
        modifier = modifier.size(width = width, height = height),
        shape = shape,
    )
}

private fun Modifier.stackCardShimmerLayer(
    offsetX: Dp,
    offsetY: Dp,
    rotationZ: Float,
): Modifier = this
    .offset(x = offsetX, y = offsetY)
    .graphicsLayer {
        this.rotationZ = rotationZ
        transformOrigin = TransformOrigin.Center
    }