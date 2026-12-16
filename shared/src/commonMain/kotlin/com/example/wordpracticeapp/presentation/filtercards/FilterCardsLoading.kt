package com.example.wordpracticeapp.presentation.filtercards

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButtonLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBackButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenSubtitleLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenTitleLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerBone
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerChipLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerLineLoading
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
internal fun FilterCardsLoading(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val horizontal = WordPracticeDimens.screenHorizontal
    val headerTop = WordPracticeDimens.editCategoriesHeaderTop
    val bodyTopInset =
        headerTop + WordPracticeDimens.screenBackButtonTouchSize + WordPracticeSpacing.space3
    val footerBottom = WordPracticeDimens.filterCardsFooterBottom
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
                        .fillMaxWidth()
                        .padding(horizontal = horizontal)
                        .padding(top = bodyTopInset),
                    verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space5),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1)) {
                        WordPracticeScreenTitleLoading(
                            width = WordPracticeDimens.editCategoriesLoadingTitleWidth,
                        )
                        WordPracticeScreenSubtitleLoading(
                            width = WordPracticeDimens.editCategoriesLoadingSubtitleWidth,
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3)) {
                        FilterCardsSectionTitleShimmer()
                        WordPracticeShimmerBone(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(WordPracticeDimens.filterCardsLanguageDirectionSegmentedHeight),
                            shape = RoundedCornerShape(WordPracticeRadii.pill),
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3)) {
                        FilterCardsSectionTitleShimmer()
                        Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3)) {
                            repeat(3) {
                                WordPracticeShimmerBone(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(WordPracticeDimens.filterCardsModeRowMinHeight),
                                    shape = RoundedCornerShape(WordPracticeRadii.lg),
                                )
                            }
                        }
                    }
                    RowOfCountChipShimmers()
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(colors.bg)
                        .navigationBarsPadding()
                        .padding(horizontal = horizontal)
                        .padding(bottom = footerBottom),
                ) {
                    WordPracticeButterButtonLoading()
                }
            }
            WordPracticeScreenBackButton(
                contentDescription = strings.navigateBackContentDescription,
                onClick = onBackClick,
                modifier = Modifier
                    .padding(horizontal = horizontal)
                    .padding(top = headerTop),
            )
        }
    }
}

@Composable
private fun FilterCardsSectionTitleShimmer() {
    WordPracticeShimmerLineLoading(
        width = WordPracticeDimens.filterCardsSectionTitleLoadingWidth,
        height = WordPracticeDimens.filterCardsSectionTitleLoadingHeight,
    )
}

@Composable
private fun RowOfCountChipShimmers() {
    Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3)) {
        FilterCardsSectionTitleShimmer()
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
        ) {
            WordPracticeShimmerChipLoading(
                width = WordPracticeDimens.filterCardsCountChipShimmerWidthAll,
            )
            repeat(5) {
                WordPracticeShimmerChipLoading(
                    width = WordPracticeDimens.filterCardsCountChipShimmerWidthNumeric,
                )
            }
        }
    }
}

@Preview(name = "Filter cards loading — light", showBackground = true)
@Composable
private fun FilterCardsLoadingPreview() {
    FilterCardsPreviewTheme(dark = false) {
        FilterCardsLoading(onBackClick = {})
    }
}