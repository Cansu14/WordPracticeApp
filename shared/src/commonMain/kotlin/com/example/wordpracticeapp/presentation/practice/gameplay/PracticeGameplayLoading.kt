package com.example.wordpracticeapp.presentation.practice.gameplay

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeGameplayCardOnlyCardLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBottomActionLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeGameplayQuestionCardLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeGameplayWritingCardLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBackButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenTitleLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerBone
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_HEIGHT_DP
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_WIDTH_DP
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.root.screenHeaderTop
import com.example.wordpracticeapp.domain.practice.PRACTICE_CARD_ONLY_PAGE_SIZE
import com.example.wordpracticeapp.domain.practice.PRACTICE_MC_PAGE_SIZE
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

enum class PracticeGameplayLoadingLayout {
    MultipleChoice,
    Writing,
    CardOnly,
}

@Composable
fun PracticeGameplayLoading(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    layout: PracticeGameplayLoadingLayout = PracticeGameplayLoadingLayout.MultipleChoice,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val horizontal = WordPracticeDimens.screenHorizontal
    val headerTop = screenHeaderTop(WordPracticeDimens.editCategoriesHeaderTop)
    WordPracticeShimmerHost {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(colors.bg),
        ) {
            val pinAction = layout == PracticeGameplayLoadingLayout.Writing
            Column(modifier = Modifier.fillMaxSize()) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = horizontal)
                            .padding(top = headerTop),
                        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space4),
                    ) {
                        PracticeGameplayHeaderLoading()
                        when (layout) {
                            PracticeGameplayLoadingLayout.MultipleChoice -> {
                                repeat(PRACTICE_MC_PAGE_SIZE) {
                                    WordPracticeGameplayQuestionCardLoading()
                                }
                            }
                            PracticeGameplayLoadingLayout.Writing -> {
                                WordPracticeGameplayWritingCardLoading()
                            }
                            PracticeGameplayLoadingLayout.CardOnly -> {
                                repeat(PRACTICE_CARD_ONLY_PAGE_SIZE) {
                                    WordPracticeGameplayCardOnlyCardLoading()
                                }
                            }
                        }
                    }
                    if (!pinAction) {
                        WordPracticeScreenBottomActionLoading()
                    }
                }
                if (pinAction) {
                    WordPracticeScreenBottomActionLoading()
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

@Composable
private fun PracticeGameplayHeaderLoading() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(modifier = Modifier.size(WordPracticeDimens.screenBackButtonTouchSize))
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
        ) {
            WordPracticeScreenTitleLoading(
                width = WordPracticeDimens.editCategoriesLoadingTitleWidth,
            )
            WordPracticeShimmerBone(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(WordPracticeDimens.practiceGameplayProgressHeight),
                shape = RoundedCornerShape(WordPracticeRadii.pill),
            )
        }
    }
}

@Preview(
    name = "Gameplay loading MC — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun PracticeGameplayLoadingMcPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeGameplayLoading(
            onBackClick = {},
            layout = PracticeGameplayLoadingLayout.MultipleChoice,
        )
    }
}
