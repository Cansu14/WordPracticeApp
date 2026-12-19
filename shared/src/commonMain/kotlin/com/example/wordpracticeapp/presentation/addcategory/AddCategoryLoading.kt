package com.example.wordpracticeapp.presentation.addcategory

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButtonLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCenteredShimmerLineLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenTitleLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerBone
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeOpacities
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme

@Composable
internal fun AddCategoryLoading(
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    WordPracticeShimmerHost {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .background(colors.surface)
                .navigationBarsPadding()
                .padding(
                    start = WordPracticeDimens.screenHorizontal,
                    end = WordPracticeDimens.screenHorizontal,
                    top = 10.dp,
                    bottom = WordPracticeSpacing.space2,
                ),
        ) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .width(40.dp)
                    .height(4.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(colors.text2.copy(alpha = WordPracticeOpacities.sheetDragHandle)),
            )
            WordPracticeScreenTitleLoading(
                width = WordPracticeDimens.addCategoryLoadingTitleWidth,
                modifier = Modifier.padding(top = WordPracticeSpacing.space2),
            )
            WordPracticeShimmerBone(
                modifier = Modifier
                    .padding(top = WordPracticeSpacing.space4)
                    .fillMaxWidth()
                    .height(WordPracticeDimens.fieldHeight),
                shape = RoundedCornerShape(WordPracticeRadii.pill),
            )
            WordPracticeButterButtonLoading(
                modifier = Modifier
                    .padding(top = WordPracticeSpacing.space4)
                    .padding(bottom = WordPracticeSpacing.space2),
            )
            WordPracticeCenteredShimmerLineLoading(
                width = WordPracticeDimens.addCategoryLoadingCancelLabelWidth,
                height = WordPracticeDimens.homeLoadingBoneHeightMd,
                modifier = Modifier.padding(top = WordPracticeSpacing.space3),
            )
        }
    }
}

@Preview(
    name = "Add category loading — light",
    widthDp = 390,
    showBackground = true,
    backgroundColor = 0xFFFFF7F2,
)
@Composable
internal fun AddCategoryLoadingPreviewLight() {
    WordPracticeTheme {
        AddCategoryLoading(
            modifier = Modifier.background(WordPracticeTheme.colors.surface),
        )
    }
}

@Preview(
    name = "Add category loading — dark",
    widthDp = 390,
    showBackground = true,
    backgroundColor = 0xFF1B1426,
)
@Composable
internal fun AddCategoryLoadingPreviewDark() {
    WordPracticeTheme(appearance = AppearanceMode.Dark) {
        AddCategoryLoading(
            modifier = Modifier.background(WordPracticeTheme.colors.surface),
        )
    }
}