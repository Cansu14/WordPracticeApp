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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordActionError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeActionErrorBanner
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBackButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScrollContentFade
import com.example.wordpracticeapp.presentation.editcategories.viewmodel.EditCategoriesReadyContent
import com.example.wordpracticeapp.presentation.editcategories.viewmodel.EditCategoryRow
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun EditCategoriesContent(
    content: EditCategoriesReadyContent,
    onBackClick: () -> Unit,
    onAddCategoryClick: () -> Unit,
    onDeleteCategoryClick: (String) -> Unit,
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
                        content.categories.forEach { category ->
                            EditCategoriesCategoryCard(
                                name = category.name,
                                wordCount = category.wordCount,
                                deleteContentDescription = strings.editCategoriesDeleteCategoryLabel,
                                deleteInFlight = category.id in content.deletingCategoryIds,
                                deleteEnabled = category.id !in content.deletingCategoryIds,
                                onDeleteClick = { onDeleteCategoryClick(category.id) },
                            )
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
            content.actionError?.let { error ->
                WordPracticeActionErrorBanner(
                    error = error,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = WordPracticeDimens.actionErrorBannerHorizontalInset)
                        .padding(bottom = WordPracticeSpacing.space3),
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
                WordPracticeButterButton(
                    text = strings.editCategoriesAddLabel,
                    onClick = onAddCategoryClick,
                    showLeadingPlus = true,
                    labelStyle = WordPracticeTypography.editCategoriesAddCategoryLabel,
                    prominentShadow = true,
                )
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

@Preview(
    name = "Edit categories content — light",
    widthDp = EDIT_CATEGORIES_PREVIEW_WIDTH_DP,
    heightDp = EDIT_CATEGORIES_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun EditCategoriesContentPreviewLight() {
    EditCategoriesPreviewTheme(dark = false) {
        EditCategoriesContent(
            content = EditCategoriesReadyContent(
                categories = listOf(
                    EditCategoryRow(id = "1", name = "Time", wordCount = 1),
                    EditCategoryRow(id = "2", name = "Personality", wordCount = 2),
                    EditCategoryRow(id = "3", name = "Communication", wordCount = 2),
                ),
            ),
            onBackClick = {},
            onAddCategoryClick = {},
            onDeleteCategoryClick = {},
        )
    }
}

@Preview(
    name = "Edit categories content — dark",
    widthDp = EDIT_CATEGORIES_PREVIEW_WIDTH_DP,
    heightDp = EDIT_CATEGORIES_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun EditCategoriesContentPreviewDark() {
    EditCategoriesPreviewTheme(dark = true) {
        EditCategoriesContent(
            content = EditCategoriesReadyContent(
                categories = listOf(
                    EditCategoryRow(id = "1", name = "Time", wordCount = 1),
                    EditCategoryRow(id = "2", name = "Personality", wordCount = 2),
                ),
                deletingCategoryIds = setOf("1"),
            ),
            onBackClick = {},
            onAddCategoryClick = {},
            onDeleteCategoryClick = {},
        )
    }
}

@Preview(
    name = "Edit categories delete error — light",
    widthDp = EDIT_CATEGORIES_PREVIEW_WIDTH_DP,
    heightDp = EDIT_CATEGORIES_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun EditCategoriesContentDeleteErrorPreviewLight() {
    EditCategoriesPreviewTheme(dark = false) {
        EditCategoriesContent(
            content = EditCategoriesReadyContent(
                categories = listOf(
                    EditCategoryRow(id = "1", name = "Time", wordCount = 1),
                    EditCategoryRow(id = "2", name = "Personality", wordCount = 2),
                ),
                actionError = WordActionError.DeleteCategoryFailed("1"),
            ),
            onBackClick = {},
            onAddCategoryClick = {},
            onDeleteCategoryClick = {},
        )
    }
}