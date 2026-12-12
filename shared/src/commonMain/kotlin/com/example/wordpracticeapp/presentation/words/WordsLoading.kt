package com.example.wordpracticeapp.presentation.words

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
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
import androidx.compose.ui.unit.Dp
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeBottomNav
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerBone
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.wordCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun WordsLoading(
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
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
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
                        WordsLoadingWordCard()
                    }
                }
            }
            WordPracticeBottomNav(
                selectedTab = WordPracticeMainTab.Words,
                onTabSelected = onBottomTabSelected,
            )
        }
    }
}

@Composable
private fun WordsLoadingHeader(modifier: Modifier = Modifier) {
    val strings = LocalUiStrings.current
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
            Text(
                text = strings.wordsScreenTitle,
                style = WordPracticeTypography.wordsScreenTitle,
            )
            WordsLoadingSearchField(
                modifier = Modifier.padding(top = WordPracticeSpacing.space4),
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = WordPracticeSpacing.space3)
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = screenHorizontal),
            horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            WordsLoadingChip(width = WordPracticeDimens.wordsLoadingChipWidthShort)
            WordsLoadingChip(width = WordPracticeDimens.wordsLoadingChipWidthMedium)
            WordsLoadingChip(width = WordPracticeDimens.wordsLoadingChipWidthLong)
            WordsLoadingChip(width = WordPracticeDimens.wordsLoadingChipWidthMedium)
        }
    }
}

@Composable
private fun WordsLoadingSearchField(modifier: Modifier = Modifier) {
    val colors = WordPracticeTheme.colors
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(WordPracticeDimens.searchHeight)
            .clip(RoundedCornerShape(WordPracticeDimens.wordsLoadingSearchRadius))
            .background(colors.surface)
            .padding(horizontal = WordPracticeSpacing.space4),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        WordPracticeShimmerBone(
            modifier = Modifier.size(WordPracticeDimens.wordsLoadingSearchIconBone),
            shape = CircleShape,
        )
        WordPracticeShimmerBone(
            modifier = Modifier
                .width(WordPracticeDimens.wordsLoadingSearchTextWidth)
                .height(WordPracticeDimens.wordsLoadingSearchTextHeight),
        )
    }
}

@Composable
private fun WordsLoadingChip(
    width: Dp,
    modifier: Modifier = Modifier,
) {
    WordPracticeShimmerBone(
        modifier = modifier
            .width(width)
            .height(WordPracticeDimens.chipHeight),
        shape = RoundedCornerShape(WordPracticeRadii.chip),
    )
}

@Composable
private fun WordsLoadingWordCard(modifier: Modifier = Modifier) {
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
        Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2)) {
            WordPracticeShimmerBone(
                modifier = Modifier
                    .width(WordPracticeDimens.wordsLoadingWordTermWidth)
                    .height(WordPracticeDimens.homeLoadingBoneHeightMd),
            )
            WordPracticeShimmerBone(
                modifier = Modifier
                    .width(WordPracticeDimens.wordsLoadingWordTranslationWidth)
                    .height(WordPracticeDimens.homeLoadingBoneHeightSm),
            )
        }
        WordPracticeShimmerBone(
            modifier = Modifier
                .width(WordPracticeDimens.wordsLoadingWordActionWidth)
                .height(WordPracticeDimens.wordsLoadingWordActionHeight),
            shape = RoundedCornerShape(WordPracticeRadii.chip),
        )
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