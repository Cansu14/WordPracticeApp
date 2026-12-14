package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.heroCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun WordPracticeHomeWotdHeroCardLoading(
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = WordPracticeDimens.homeLoadingWotdMinHeight)
            .heroCard()
            .clip(shape)
            .background(colors.heroBg)
            .padding(WordPracticeDimens.homeWotdHeroPadding),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
    ) {
        WordPracticeHeroShimmerBone(
            modifier = Modifier
                .width(WordPracticeDimens.homeLoadingWotdEyebrowWidth)
                .height(WordPracticeDimens.homeLoadingBoneHeightSm),
        )
        WordPracticeHeroShimmerBone(
            modifier = Modifier
                .width(WordPracticeDimens.homeLoadingWotdTermWidth)
                .height(WordPracticeDimens.homeLoadingBoneHeightLg),
        )
        WordPracticeHeroShimmerBone(
            modifier = Modifier
                .width(WordPracticeDimens.homeLoadingWotdTranslationWidth)
                .height(WordPracticeDimens.homeLoadingBoneHeightSm),
        )
        Spacer(modifier = Modifier.height(WordPracticeSpacing.space2))
        WordPracticeHeroShimmerBone(
            modifier = Modifier
                .fillMaxWidth()
                .height(WordPracticeDimens.primaryButtonHeight),
            shape = RoundedCornerShape(WordPracticeRadii.lg),
        )
    }
}