package com.example.wordpracticeapp.presentation.practice

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButtonLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeHomeWotdHeroCardLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenTitleLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerChipLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerLineLoading
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_HEIGHT_DP
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_WIDTH_DP
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticePreview
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun PracticeLoading(modifier: Modifier = Modifier) {
    val colors = WordPracticeTheme.colors
    val screenHorizontal = WordPracticeDimens.screenHorizontal
    WordPracticeShimmerHost {
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(colors.bg),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        top = WordPracticeDimens.homeHeaderTop,
                        start = screenHorizontal,
                        end = screenHorizontal,
                    ),
            ) {
                WordPracticeScreenTitleLoading(
                    width = WordPracticeDimens.wordsLoadingScreenTitleWidth,
                )
                WordPracticeShimmerLineLoading(
                    width = WordPracticeDimens.practiceLoadingSubtitleWidth,
                    height = WordPracticeDimens.homeLoadingBoneHeightMd,
                    modifier = Modifier.padding(top = WordPracticeDimens.loginTitleSubtitleGap),
                )
                WordPracticeShimmerLineLoading(
                    width = WordPracticeDimens.practiceLoadingChooseCategoryWidth,
                    height = WordPracticeDimens.homeLoadingBoneHeightLg,
                    modifier = Modifier.padding(top = WordPracticeDimens.practiceSubtitleToChooseCategoryGap),
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = WordPracticeSpacing.space3)
                    .padding(horizontal = screenHorizontal),
                horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
            ) {
                WordPracticeShimmerChipLoading(width = WordPracticeDimens.wordsLoadingChipWidthShort)
                WordPracticeShimmerChipLoading(width = WordPracticeDimens.wordsLoadingChipWidthMedium)
                WordPracticeShimmerChipLoading(width = WordPracticeDimens.wordsLoadingChipWidthLong)
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = screenHorizontal,
                        end = screenHorizontal,
                        top = WordPracticeSpacing.space4,
                        bottom = WordPracticeDimens.practiceContentBottomPadding,
                    ),
                verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space4),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(WordPracticeDimens.practiceLoadingHeroMinHeight),
                ) {
                    WordPracticeHomeWotdHeroCardLoading(
                        modifier = Modifier.fillMaxSize(),
                    )
                }
                WordPracticeButterButtonLoading()
            }
        }
    }
}

@Preview(
    name = "Practice loading — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_LIGHT,
)
@Composable
internal fun PracticeLoadingPreviewLight() {
    PracticePreviewTheme(dark = false) {
        PracticeLoading()
    }
}

@Preview(
    name = "Practice loading — dark",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_DARK,
)
@Composable
internal fun PracticeLoadingPreviewDark() {
    PracticePreviewTheme(dark = true) {
        PracticeLoading()
    }
}