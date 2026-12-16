package com.example.wordpracticeapp.presentation.editcategories

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButtonLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBackButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScrollContentFade
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeEditCategoryRowLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenSubtitleLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenTitleLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
fun EditCategoriesLoading(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val horizontal = WordPracticeDimens.screenHorizontal
    val headerTop = WordPracticeDimens.editCategoriesHeaderTop
    val scrollTopInset =
        headerTop + WordPracticeDimens.screenBackButtonTouchSize + WordPracticeSpacing.space3
    val listFadeHeight = WordPracticeDimens.editCategoriesListFadeHeight
    val footerBottom = WordPracticeDimens.editCategoriesFooterBottom
    WordPracticeShimmerHost {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(colors.bg),
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = horizontal)
                            .padding(top = scrollTopInset),
                    ) {
                        WordPracticeScreenTitleLoading(
                            width = WordPracticeDimens.editCategoriesLoadingTitleWidth,
                        )
                        WordPracticeScreenSubtitleLoading(
                            width = WordPracticeDimens.editCategoriesLoadingSubtitleWidth,
                            modifier = Modifier.padding(top = WordPracticeSpacing.space1),
                        )
                        Column(
                            modifier = Modifier.padding(top = WordPracticeSpacing.space4),
                            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
                        ) {
                            repeat(WordPracticeDimens.editCategoriesLoadingCardCount) {
                                WordPracticeEditCategoryRowLoading()
                            }
                        }
                        Spacer(
                            Modifier.height(
                                listFadeHeight + WordPracticeSpacing.space3,
                            ),
                        )
                    }
                    WordPracticeScrollContentFade(
                        fadeColor = colors.bg,
                        height = listFadeHeight,
                        modifier = Modifier.align(Alignment.BottomCenter),
                    )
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
                    .align(Alignment.TopStart)
                    .padding(horizontal = horizontal)
                    .padding(top = headerTop),
            )
        }
    }
}

@Preview(
    name = "Edit categories loading — light",
    widthDp = EDIT_CATEGORIES_PREVIEW_WIDTH_DP,
    heightDp = EDIT_CATEGORIES_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun EditCategoriesLoadingPreviewLight() {
    EditCategoriesPreviewTheme(dark = false) {
        EditCategoriesLoading(onBackClick = {})
    }
}

@Preview(
    name = "Edit categories loading — dark",
    widthDp = EDIT_CATEGORIES_PREVIEW_WIDTH_DP,
    heightDp = EDIT_CATEGORIES_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun EditCategoriesLoadingPreviewDark() {
    EditCategoriesPreviewTheme(dark = true) {
        EditCategoriesLoading(onBackClick = {})
    }
}
