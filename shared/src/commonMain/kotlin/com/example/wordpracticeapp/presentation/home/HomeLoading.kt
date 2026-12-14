package com.example.wordpracticeapp.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeBottomNav
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeHomePracticeSummaryCardLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeHomeWotdHeroCardLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeLoadingSectionBlock
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerLineLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeWordCardLoading
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun HomeLoading(
    onBottomTabSelected: (WordPracticeMainTab) -> Unit = {},
    modifier: Modifier = Modifier,
) {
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
                    .padding(
                        top = WordPracticeDimens.homeHeaderTop,
                        start = WordPracticeDimens.screenHorizontal,
                        end = WordPracticeDimens.screenHorizontal,
                        bottom = WordPracticeSpacing.space4,
                    ),
                verticalArrangement = Arrangement.spacedBy(WordPracticeDimens.homeSectionGap),
            ) {
                WordPracticeShimmerLineLoading(
                    width = WordPracticeDimens.homeLoadingHeadlineWidth,
                    height = WordPracticeDimens.homeLoadingHeadlineHeight,
                )
                WordPracticeHomeWotdHeroCardLoading()
                WordPracticeHomePracticeSummaryCardLoading()
                WordPracticeLoadingSectionBlock(
                    titleBoneWidth = WordPracticeDimens.homeLoadingSectionTitleWidth,
                    titleToContentGap = WordPracticeDimens.homeLoadingRecentlyAddedTitleToCardsGap,
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3)) {
                        WordPracticeWordCardLoading()
                        WordPracticeWordCardLoading()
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