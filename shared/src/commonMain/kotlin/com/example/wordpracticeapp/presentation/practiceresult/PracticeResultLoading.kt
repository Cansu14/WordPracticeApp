package com.example.wordpracticeapp.presentation.practiceresult

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButtonLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenTitleLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerBone
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing

/** Compact shimmer for the centered finish dialog (not a full-screen gameplay loading). */
@Composable
fun PracticeResultLoading(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    WordPracticeShimmerHost {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(WordPracticeSpacing.space5),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
        ) {
            WordPracticeScreenTitleLoading(
                width = WordPracticeDimens.editCategoriesLoadingTitleWidth,
            )
            WordPracticeShimmerBone(
                modifier = Modifier
                    .fillMaxWidth(0.55f)
                    .height(WordPracticeDimens.editCategoriesLoadingCountHeight),
            )
            WordPracticeShimmerBone(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(WordPracticeDimens.practiceResultDialogRingSize),
                shape = RoundedCornerShape(WordPracticeRadii.wordCard),
            )
            repeat(3) {
                WordPracticeShimmerBone(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(WordPracticeDimens.practiceGameplayOptionMinHeight),
                    shape = RoundedCornerShape(WordPracticeRadii.xl),
                )
            }
            WordPracticeButterButtonLoading()
        }
    }
}

@Preview(name = "Practice result loading — light", showBackground = true)
@Composable
private fun PracticeResultLoadingPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeResultLoading(onBackClick = {})
    }
}
