package com.example.wordpracticeapp.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeBottomNav
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeHeroShimmerBone
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerBone
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.heroCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.softCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.wordCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun HomeLoading(
    onBottomTabSelected: (WordPracticeMainTab) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    WordPracticeShimmerHost {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(colors.bg),
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(
                        top = WordPracticeDimens.homeHeaderTop,
                        start = WordPracticeDimens.screenHorizontal,
                        end = WordPracticeDimens.screenHorizontal,
                        bottom = WordPracticeSpacing.space4,
                    ),
                verticalArrangement = Arrangement.spacedBy(WordPracticeDimens.homeSectionGap),
            ) {
                Text(
                    text = strings.homeHeadline,
                    style = WordPracticeTypography.loginTitle,
                )
                HomeLoadingWotdCard()
                HomeLoadingPracticeCard()
                Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1)) {
                    WordPracticeShimmerBone(
                        modifier = Modifier
                            .width(WordPracticeDimens.homeLoadingSectionTitleWidth)
                            .height(WordPracticeDimens.homeLoadingBoneHeightMd),
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3)) {
                        HomeLoadingWordCard()
                        HomeLoadingWordCard()
                    }
                }
            }
            WordPracticeBottomNav(
                selectedTab = WordPracticeMainTab.Home,
                onTabSelected = onBottomTabSelected,
            )
        }
    }
}

@Composable
private fun HomeLoadingWotdCard(modifier: Modifier = Modifier) {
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

@Composable
private fun HomeLoadingPracticeCard(modifier: Modifier = Modifier) {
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

@Composable
private fun HomeLoadingWordCard(modifier: Modifier = Modifier) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.wordCard)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = WordPracticeDimens.homeWordCardMinHeight)
            .wordCard()
            .clip(shape)
            .background(colors.surface)
            .padding(
                start = WordPracticeSpacing.space5,
                end = WordPracticeSpacing.space4,
                top = WordPracticeSpacing.space4,
                bottom = WordPracticeSpacing.space4,
            ),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        WordPracticeShimmerBone(
            modifier = Modifier
                .width(WordPracticeDimens.homeLoadingWordTermWidth)
                .height(WordPracticeDimens.homeLoadingBoneHeightMd),
        )
        WordPracticeShimmerBone(
            modifier = Modifier.size(WordPracticeDimens.homeLoadingWordActionSize),
            shape = RoundedCornerShape(WordPracticeRadii.md),
        )
    }
}

@Preview(
    name = "Home loading — light",
    widthDp = HOME_PREVIEW_WIDTH_DP,
    heightDp = HOME_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = 0xFFFFF7F2,
)
@Composable
internal fun HomeLoadingPreviewLight() {
    HomePreviewTheme(dark = false) {
        HomeLoading()
    }
}

@Preview(
    name = "Home loading — dark",
    widthDp = HOME_PREVIEW_WIDTH_DP,
    heightDp = HOME_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = 0xFF1B1426,
)
@Composable
internal fun HomeLoadingPreviewDark() {
    HomePreviewTheme(dark = true) {
        HomeLoading()
    }
}