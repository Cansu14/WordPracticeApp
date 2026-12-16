package com.example.wordpracticeapp.presentation.practice.session

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBackButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenSubtitleLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenTitleLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerBone
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
internal fun PracticeSessionLoading(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val horizontal = WordPracticeDimens.screenHorizontal
    val headerTop = WordPracticeDimens.editCategoriesHeaderTop
    val scrollTopInset =
        headerTop + WordPracticeDimens.screenBackButtonTouchSize + WordPracticeSpacing.space3
    WordPracticeShimmerHost {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(colors.bg),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = horizontal)
                    .padding(top = scrollTopInset),
                verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space4),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1)) {
                    WordPracticeScreenTitleLoading(
                        width = WordPracticeDimens.editCategoriesLoadingTitleWidth,
                    )
                    WordPracticeScreenSubtitleLoading(
                        width = WordPracticeDimens.editCategoriesLoadingSubtitleWidth,
                    )
                }
                repeat(4) {
                    Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1)) {
                        WordPracticeScreenTitleLoading(
                            width = WordPracticeDimens.editCategoriesLoadingTitleWidth,
                        )
                        WordPracticeShimmerBone(
                            modifier = Modifier
                                .fillMaxWidth(0.6f)
                                .height(WordPracticeDimens.editCategoriesLoadingNameHeight),
                        )
                    }
                }
                Spacer(Modifier.weight(1f))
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

@Preview(name = "Practice session loading — light", showBackground = true)
@Composable
private fun PracticeSessionLoadingPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeSessionLoading(onBackClick = {})
    }
}