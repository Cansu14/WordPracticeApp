package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.searchField
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.wordCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

/** Shimmer matching Multiple Choice question card (index + prompt + option rows). */
@Composable
fun WordPracticeGameplayQuestionCardLoading(
    modifier: Modifier = Modifier,
    optionCount: Int = 4,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.wordCard)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .wordCard()
            .background(colors.surface, shape)
            .padding(WordPracticeSpacing.space4),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            WordPracticeShimmerBone(
                modifier = Modifier.size(WordPracticeDimens.practiceGameplayIndexBadgeSize),
                shape = CircleShape,
            )
            WordPracticeShimmerBone(
                modifier = Modifier
                    .weight(1f)
                    .height(WordPracticeDimens.editCategoriesLoadingNameHeight),
            )
        }
        repeat(optionCount) {
            WordPracticeShimmerBone(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(WordPracticeDimens.practiceGameplayOptionMinHeight),
                shape = RoundedCornerShape(WordPracticeRadii.pill),
            )
        }
    }
}

/** Shimmer matching Writing prompt hero + answer field with hint circle. */
@Composable
fun WordPracticeGameplayWritingCardLoading(
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val promptShape = RoundedCornerShape(WordPracticeRadii.wordCard)
    val answerShape = RoundedCornerShape(WordPracticeRadii.lg)
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space4),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = WordPracticeDimens.practiceGameplayPromptCardMinHeight)
                .background(colors.heroBg, promptShape)
                .padding(WordPracticeSpacing.space5),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                WordPracticeShimmerBone(
                    modifier = Modifier
                        .width(WordPracticeDimens.homeLoadingWotdEyebrowWidth)
                        .height(WordPracticeDimens.editCategoriesLoadingCountHeight),
                )
                WordPracticeShimmerBone(
                    modifier = Modifier
                        .width(WordPracticeDimens.wordCardLoadingCategoryChipWidth)
                        .height(WordPracticeDimens.wordCardLoadingCategoryChipHeight),
                    shape = RoundedCornerShape(WordPracticeRadii.pill),
                )
            }
            WordPracticeShimmerBone(
                modifier = Modifier
                    .fillMaxWidth(0.55f)
                    .height(WordPracticeDimens.practiceGameplayLoadingTermHeight),
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .searchField()
                .background(colors.surface, answerShape)
                .border(WordPracticeDimens.fieldBorderWidth, colors.border, answerShape)
                .padding(WordPracticeSpacing.space4),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
        ) {
            WordPracticeShimmerBone(
                modifier = Modifier
                    .fillMaxWidth(0.32f)
                    .height(WordPracticeDimens.editCategoriesLoadingCountHeight),
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
            ) {
                WordPracticeShimmerBone(
                    modifier = Modifier
                        .weight(1f)
                        .height(WordPracticeDimens.editCategoriesLoadingNameHeight),
                )
                WordPracticeShimmerBone(
                    modifier = Modifier.size(WordPracticeDimens.practiceGameplayHintButtonSize),
                    shape = CircleShape,
                )
            }
        }
    }
}

/** Shimmer matching Card Only flashcard (index, prompt, divider, reveal box). */
@Composable
fun WordPracticeGameplayCardOnlyCardLoading(
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.wordCard)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = WordPracticeDimens.practiceGameplayLoadingCardHeight)
            .wordCard()
            .background(colors.surface, shape)
            .padding(WordPracticeSpacing.space4),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            WordPracticeShimmerBone(
                modifier = Modifier.size(WordPracticeDimens.practiceGameplayIndexBadgeSize),
                shape = CircleShape,
            )
            WordPracticeShimmerBone(
                modifier = Modifier
                    .weight(1f)
                    .height(WordPracticeDimens.editCategoriesLoadingCountHeight),
            )
            WordPracticeShimmerBone(
                modifier = Modifier
                    .width(WordPracticeDimens.wordCardLoadingCategoryChipWidth)
                    .height(WordPracticeDimens.wordCardLoadingCategoryChipHeight),
                shape = RoundedCornerShape(WordPracticeRadii.pill),
            )
        }
        WordPracticeShimmerBone(
            modifier = Modifier
                .fillMaxWidth(0.62f)
                .height(WordPracticeDimens.practiceGameplayLoadingPromptTitleHeight),
        )
        HorizontalDivider(color = colors.border)
        WordPracticeShimmerBone(
            modifier = Modifier
                .fillMaxWidth(0.3f)
                .height(WordPracticeDimens.editCategoriesLoadingCountHeight),
        )
        WordPracticeShimmerBone(
            modifier = Modifier
                .fillMaxWidth()
                .height(WordPracticeDimens.practiceGameplayCardRevealMinHeight),
            shape = RoundedCornerShape(WordPracticeRadii.lg),
        )
    }
}

@Preview(name = "Gameplay question card loading", showBackground = true, widthDp = 360)
@Composable
private fun WordPracticeGameplayQuestionCardLoadingPreview() {
    PracticePreviewTheme(dark = false) {
        Box(Modifier.padding(WordPracticeSpacing.space4)) {
            WordPracticeGameplayQuestionCardLoading()
        }
    }
}

@Preview(name = "Gameplay writing card loading", showBackground = true, widthDp = 360)
@Composable
private fun WordPracticeGameplayWritingCardLoadingPreview() {
    PracticePreviewTheme(dark = false) {
        Box(Modifier.padding(WordPracticeSpacing.space4)) {
            WordPracticeGameplayWritingCardLoading()
        }
    }
}

@Preview(name = "Gameplay card-only card loading", showBackground = true, widthDp = 360)
@Composable
private fun WordPracticeGameplayCardOnlyCardLoadingPreview() {
    PracticePreviewTheme(dark = false) {
        Box(Modifier.padding(WordPracticeSpacing.space4)) {
            WordPracticeGameplayCardOnlyCardLoading()
        }
    }
}
