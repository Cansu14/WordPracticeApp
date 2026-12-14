package com.example.wordpracticeapp.presentation.words

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeBottomNav
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeFabLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSearchFieldLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerChipLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenTitleLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeWordCardLoading
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun WordsLoading(
    onBottomTabSelected: (WordPracticeMainTab) -> Unit = {},
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    WordPracticeShimmerHost {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(colors.bg),
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                ) {
                    WordsLoadingHeader()
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                start = WordPracticeDimens.screenHorizontal,
                                end = WordPracticeDimens.screenHorizontal,
                                top = WordPracticeSpacing.space3,
                                bottom = WordPracticeDimens.wordsListBottomPadding,
                            ),
                        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
                    ) {
                        repeat(WordPracticeDimens.wordsLoadingCardCount) {
                            WordPracticeWordCardLoading()
                        }
                    }
                }
                WordPracticeBottomNav(
                    selectedTab = WordPracticeMainTab.Words,
                    onTabSelected = onBottomTabSelected,
                )
            }
            WordPracticeFabLoading(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(
                        end = WordPracticeDimens.screenHorizontal,
                        bottom = WordPracticeDimens.wordsFabBottomInset,
                    ),
            )
        }
    }
}

@Composable
private fun WordsLoadingHeader(modifier: Modifier = Modifier) {
    val screenHorizontal = WordPracticeDimens.screenHorizontal
    Column(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    top = WordPracticeDimens.wordsHeaderTop,
                    start = screenHorizontal,
                    end = screenHorizontal,
                ),
        ) {
            WordPracticeScreenTitleLoading(
                width = WordPracticeDimens.wordsLoadingScreenTitleWidth,
            )
            WordPracticeSearchFieldLoading(
                modifier = Modifier.padding(top = WordPracticeSpacing.space4),
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = WordPracticeSpacing.space3)
                .padding(horizontal = screenHorizontal),
            horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            WordPracticeShimmerChipLoading(width = WordPracticeDimens.wordsLoadingChipWidthShort)
            WordPracticeShimmerChipLoading(width = WordPracticeDimens.wordsLoadingChipWidthMedium)
            WordPracticeShimmerChipLoading(width = WordPracticeDimens.wordsLoadingChipWidthLong)
            WordPracticeShimmerChipLoading(width = WordPracticeDimens.wordsLoadingChipWidthMedium)
        }
    }
}

@Preview(
    name = "Words loading — light",
    widthDp = WORDS_PREVIEW_WIDTH_DP,
    heightDp = WORDS_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = 0xFFFFF7F2,
)
@Composable
internal fun WordsLoadingPreviewLight() {
    WordsPreviewTheme(dark = false) {
        WordsLoading()
    }
}

@Preview(
    name = "Words loading — dark",
    widthDp = WORDS_PREVIEW_WIDTH_DP,
    heightDp = WORDS_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = 0xFF1B1426,
)
@Composable
internal fun WordsLoadingPreviewDark() {
    WordsPreviewTheme(dark = true) {
        WordsLoading()
    }
}