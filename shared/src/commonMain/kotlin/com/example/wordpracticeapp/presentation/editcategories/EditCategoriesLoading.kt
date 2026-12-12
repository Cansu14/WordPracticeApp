package com.example.wordpracticeapp.presentation.editcategories

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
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
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBackButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerBone
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.editCategoriesCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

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
    WordPracticeShimmerHost {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(colors.bg),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = horizontal)
                    .padding(top = scrollTopInset),
            ) {
                Text(
                    text = strings.wordsEditCategoriesLabel,
                    style = WordPracticeTypography.loginTitle,
                )
                Text(
                    text = strings.editCategoriesSubtitle,
                    modifier = Modifier.padding(top = WordPracticeSpacing.space1),
                    style = WordPracticeTypography.loginSubtitle,
                    color = colors.text2,
                )
                Column(
                    modifier = Modifier.padding(top = WordPracticeSpacing.space4),
                    verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
                ) {
                    repeat(WordPracticeDimens.editCategoriesLoadingCardCount) {
                        EditCategoriesLoadingCard()
                    }
                }
                Spacer(Modifier.height(WordPracticeDimens.editCategoriesScrollBottomInset))
            }
            WordPracticeScreenBackButton(
                contentDescription = strings.navigateBackContentDescription,
                onClick = onBackClick,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(horizontal = horizontal)
                    .padding(top = headerTop),
            )
            WordPracticeButterButton(
                text = strings.editCategoriesAddLabel,
                onClick = {},
                enabled = false,
                showLeadingPlus = true,
                labelStyle = WordPracticeTypography.editCategoriesAddCategoryLabel,
                prominentShadow = true,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .padding(horizontal = horizontal)
                    .padding(bottom = WordPracticeDimens.editCategoriesFooterBottom)
                    .navigationBarsPadding(),
            )
        }
    }
}

@Composable
private fun EditCategoriesLoadingCard(modifier: Modifier = Modifier) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.editCategoriesCard)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = WordPracticeSpacing.space1)
            .heightIn(min = WordPracticeDimens.editCategoriesCardMinHeight)
            .editCategoriesCard()
            .background(colors.surface, shape)
            .border(
                width = WordPracticeDimens.fieldBorderWidth,
                color = colors.border,
                shape = shape,
            )
            .padding(
                start = WordPracticeSpacing.space5,
                end = WordPracticeSpacing.space3,
                top = WordPracticeSpacing.space3,
                bottom = WordPracticeSpacing.space3,
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
        ) {
            WordPracticeShimmerBone(
                modifier = Modifier
                    .width(WordPracticeDimens.editCategoriesLoadingNameWidth)
                    .height(WordPracticeDimens.editCategoriesLoadingNameHeight),
            )
            WordPracticeShimmerBone(
                modifier = Modifier
                    .width(WordPracticeDimens.editCategoriesLoadingCountWidth)
                    .height(WordPracticeDimens.editCategoriesLoadingCountHeight),
            )
        }
        WordPracticeShimmerBone(
            modifier = Modifier.size(WordPracticeDimens.editCategoriesRowDeleteButtonSize),
            shape = CircleShape,
        )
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
