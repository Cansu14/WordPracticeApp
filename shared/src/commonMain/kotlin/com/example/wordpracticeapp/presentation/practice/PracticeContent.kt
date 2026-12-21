package com.example.wordpracticeapp.presentation.practice

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeActionErrorBanner
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCategoryChip
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCategoryChipLabelTone
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticePlayIcon
import com.example.wordpracticeapp.presentation.practice.composable.PracticeSessionHeroCard
import com.example.wordpracticeapp.domain.words.LIBRARY_CATEGORY_FILTER_ALL_ID
import com.example.wordpracticeapp.domain.words.LIBRARY_CATEGORY_FILTER_UNCATEGORIZED_ID
import com.example.wordpracticeapp.domain.words.LibraryCategory
import com.example.wordpracticeapp.domain.words.LibraryCategoryFilter
import com.example.wordpracticeapp.presentation.practice.viewmodel.PracticeReadyContent
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_HEIGHT_DP
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_WIDTH_DP
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.root.screenHeaderTop
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticePreview
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun PracticeContent(
    content: PracticeReadyContent,
    onCategoryChipClick: (String) -> Unit,
    onFilterCardsClick: () -> Unit,
    onStartPracticeClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val chipScroll = rememberScrollState()
    val screenHorizontal = WordPracticeDimens.screenHorizontal
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg)
            .verticalScroll(rememberScrollState()),
    ) {
        Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        top = screenHeaderTop(WordPracticeDimens.homeHeaderTop),
                        start = screenHorizontal,
                        end = screenHorizontal,
                    ),
            ) {
                Text(
                    text = strings.homeNavPracticeLabel,
                    style = WordPracticeTypography.wordsScreenTitle,
                )
                Text(
                    text = strings.practiceScreenSubtitle,
                    modifier = Modifier.padding(top = WordPracticeDimens.loginTitleSubtitleGap),
                    style = WordPracticeTypography.loginSubtitle,
                )
                Text(
                    text = strings.practiceChooseCategoryTitle,
                    modifier = Modifier.padding(top = WordPracticeDimens.practiceSubtitleToChooseCategoryGap),
                    style = WordPracticeTypography.homePracticeTitle,
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = WordPracticeSpacing.space3)
                    .horizontalScroll(chipScroll),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
            ) {
                Box(Modifier.width(screenHorizontal))
                WordPracticeCategoryChip(
                    label = strings.wordsFilterAllLabel,
                    selected = content.categoryFilter is LibraryCategoryFilter.All,
                    onClick = { onCategoryChipClick(LIBRARY_CATEGORY_FILTER_ALL_ID) },
                    unselectedLabelTone = WordPracticeCategoryChipLabelTone.Prominent,
                )
                WordPracticeCategoryChip(
                    label = strings.wordsFilterUncategorizedLabel,
                    selected = content.categoryFilter is LibraryCategoryFilter.Categories &&
                        LIBRARY_CATEGORY_FILTER_UNCATEGORIZED_ID in content.categoryFilter.ids,
                    onClick = { onCategoryChipClick(LIBRARY_CATEGORY_FILTER_UNCATEGORIZED_ID) },
                    unselectedLabelTone = WordPracticeCategoryChipLabelTone.Prominent,
                )
                content.categories.forEach { category ->
                    val selected = content.categoryFilter is LibraryCategoryFilter.Categories &&
                        category.id in content.categoryFilter.ids
                    WordPracticeCategoryChip(
                        label = category.name,
                        selected = selected,
                        onClick = { onCategoryChipClick(category.id) },
                        unselectedLabelTone = WordPracticeCategoryChipLabelTone.Prominent,
                    )
                }
                Box(Modifier.width(screenHorizontal))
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
                verticalArrangement = Arrangement.spacedBy(WordPracticeDimens.practiceHeroToStartPracticeGap),
            ) {
                PracticeSessionHeroCard(onFilterCardsClick = onFilterCardsClick)
                content.actionError?.let { error ->
                    WordPracticeActionErrorBanner(
                        error = error,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
                WordPracticeButterButton(
                    text = strings.practiceStartPracticeLabel,
                    onClick = onStartPracticeClick,
                    prominentShadow = true,
                    leadingIcon = { tint -> WordPracticePlayIcon(tint = tint) },
                )
            }
    }
}

@Preview(
    name = "Practice content — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_LIGHT,
)
@Composable
internal fun PracticeContentPreviewLight() {
    PracticePreviewTheme(dark = false) {
        PracticeContent(
            content = previewPracticeReadyContent(),
            onCategoryChipClick = {},
            onFilterCardsClick = {},
            onStartPracticeClick = {},
        )
    }
}

@Preview(
    name = "Practice content — dark",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_DARK,
)
@Composable
internal fun PracticeContentPreviewDark() {
    PracticePreviewTheme(dark = true) {
        PracticeContent(
            content = previewPracticeReadyContent(),
            onCategoryChipClick = {},
            onFilterCardsClick = {},
            onStartPracticeClick = {},
        )
    }
}

internal fun previewPracticeReadyContent(): PracticeReadyContent = PracticeReadyContent(
    categories = listOf(
        LibraryCategory(id = "1", name = "Time"),
        LibraryCategory(id = "2", name = "Personality"),
        LibraryCategory(id = "3", name = "Communication"),
    ),
    categoryFilter = LibraryCategoryFilter.All,
)