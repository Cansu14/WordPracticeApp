package com.example.wordpracticeapp.presentation.words

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeActionErrorBanner
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCategoryChip
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCategorySettingsIcon
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCircleIconButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeFab
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSearchField
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeWordCard
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.wordTranslationDisplay
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.i18n.wordsVisibleCountLabel
import com.example.wordpracticeapp.presentation.root.screenHeaderTop
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography
import com.example.wordpracticeapp.domain.words.LIBRARY_CATEGORY_FILTER_ALL_ID
import com.example.wordpracticeapp.domain.words.LIBRARY_CATEGORY_FILTER_UNCATEGORIZED_ID
import com.example.wordpracticeapp.domain.words.LibraryCategoryFilter
import com.example.wordpracticeapp.presentation.words.viewmodel.WordsCategoryOption
import com.example.wordpracticeapp.presentation.words.viewmodel.WordsListWord
import com.example.wordpracticeapp.presentation.words.viewmodel.WordsReadyContent

@Composable
fun WordsContent(
    content: WordsReadyContent,
    onSearchQueryChange: (String) -> Unit,
    onCategoryChipClick: (String) -> Unit,
    onWordCardClick: (String) -> Unit,
    onDeleteWordClick: (String) -> Unit,
    onAddWordClick: () -> Unit,
    onEditCategoriesClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val cardInset = WordPracticeDimens.wordCardHorizontalInset
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg),
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
            ) {
                WordsHeader(
                    visibleCount = content.visibleWords.size,
                    searchQuery = content.searchQuery,
                    onSearchQueryChange = onSearchQueryChange,
                    categories = content.categories,
                    categoryFilter = content.categoryFilter,
                    onCategoryChipClick = onCategoryChipClick,
                    onEditCategoriesClick = onEditCategoriesClick,
                )
                val showNoResults = content.searchQuery.isNotBlank() && content.visibleWords.isEmpty()
                if (showNoResults) {
                    WordsNoResultsContent(
                        searchQuery = content.searchQuery,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                start = cardInset,
                                end = cardInset,
                                top = WordPracticeDimens.wordsNoResultsTopPadding,
                                bottom = WordPracticeDimens.wordsListBottomPadding,
                            ),
                    )
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                start = cardInset,
                                end = cardInset,
                                top = WordPracticeSpacing.space3,
                                bottom = WordPracticeDimens.wordsListBottomPadding,
                            ),
                        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
                    ) {
                        content.visibleWords.forEach { word ->
                            val deleting = content.deletingWordIds.contains(word.id)
                            val cardEnabled = !deleting && !content.overlayBlocksWordActions
                            WordPracticeWordCard(
                                term = word.term,
                                translation = strings.wordTranslationDisplay(word.translation),
                                categoryName = word.categoryName,
                                note = word.note,
                                masteryScore = word.masteryScore,
                                deleteContentDescription = strings.homeDeleteWordLabel,
                                deleteEnabled = cardEnabled,
                                deleteInFlight = deleting,
                                cardClickEnabled = cardEnabled,
                                onCardClick = { onWordCardClick(word.id) },
                                onDeleteClick = { onDeleteWordClick(word.id) },
                            )
                        }
                    }
                }
            }
            content.actionError?.let { error ->
                WordPracticeActionErrorBanner(
                    error = error,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(
                            horizontal = WordPracticeDimens.actionErrorBannerHorizontalInset,
                            vertical = WordPracticeDimens.actionErrorBannerBottomGap,
                        ),
                )
            }
        }
        WordPracticeFab(
            onClick = onAddWordClick,
            contentDescription = strings.wordsAddWordLabel,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(
                    end = WordPracticeDimens.screenHorizontal,
                    bottom = if (content.actionError != null) {
                        WordPracticeDimens.wordsFabWithActionErrorBottomInset
                    } else {
                        WordPracticeDimens.wordsFabBottomInset
                    },
                ),
        )
    }
}

@Composable
private fun WordsHeader(
    visibleCount: Int,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    categories: List<WordsCategoryOption>,
    categoryFilter: LibraryCategoryFilter,
    onCategoryChipClick: (String) -> Unit,
    onEditCategoriesClick: () -> Unit,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val chipScroll = rememberScrollState()
    val screenHorizontal = WordPracticeDimens.wordCardHorizontalInset
    Column(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    top = screenHeaderTop(WordPracticeDimens.wordsHeaderTop),
                    start = screenHorizontal,
                    end = screenHorizontal,
                ),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = strings.wordsScreenTitle,
                    style = WordPracticeTypography.wordsScreenTitle,
                )
                Box(
                    modifier = Modifier
                        .height(WordPracticeDimens.wordsCountBadgeHeight)
                        .clip(RoundedCornerShape(WordPracticeRadii.md))
                        .background(colors.primaryContainer)
                        .padding(horizontal = WordPracticeSpacing.space3),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = strings.wordsVisibleCountLabel(visibleCount),
                        style = WordPracticeTypography.wordsCountBadge,
                    )
                }
            }
            WordPracticeSearchField(
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                placeholder = strings.wordsSearchPlaceholder,
                searchContentDescription = strings.wordsSearchPlaceholder,
                modifier = Modifier.padding(top = WordPracticeSpacing.space4),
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
            WordPracticeCircleIconButton(
                contentDescription = strings.wordsEditCategoriesLabel,
                containerColor = colors.primaryContainer,
                modifier = Modifier.padding(start = screenHorizontal),
                circleSize = WordPracticeDimens.wordsCategorySettingsButtonSize,
                onClick = onEditCategoriesClick,
            ) {
                WordPracticeCategorySettingsIcon(
                    tint = colors.onPrimaryContainer,
                    modifier = Modifier.size(WordPracticeDimens.wordsCategorySettingsIconSize),
                )
            }
            WordPracticeCategoryChip(
                label = strings.wordsFilterAllLabel,
                selected = categoryFilter is LibraryCategoryFilter.All,
                onClick = { onCategoryChipClick(LIBRARY_CATEGORY_FILTER_ALL_ID) },
            )
            WordPracticeCategoryChip(
                label = strings.wordsFilterUncategorizedLabel,
                selected = categoryFilter is LibraryCategoryFilter.Categories &&
                    LIBRARY_CATEGORY_FILTER_UNCATEGORIZED_ID in categoryFilter.ids,
                onClick = { onCategoryChipClick(LIBRARY_CATEGORY_FILTER_UNCATEGORIZED_ID) },
            )
            categories.forEach { category ->
                val selected = categoryFilter is LibraryCategoryFilter.Categories &&
                    category.id in categoryFilter.ids
                WordPracticeCategoryChip(
                    label = category.name,
                    selected = selected,
                    onClick = { onCategoryChipClick(category.id) },
                )
            }
            Box(Modifier.width(screenHorizontal))
        }
    }
}

@Preview(
    name = "Words no results — light",
    widthDp = WORDS_PREVIEW_WIDTH_DP,
    heightDp = WORDS_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun WordsNoResultsPreviewLight() {
    WordsPreviewTheme(dark = false) {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            WordsContent(
                content = previewWordsReadyContent().copy(
                    searchQuery = "zebrra",
                    visibleWords = emptyList(),
                ),
                onSearchQueryChange = {},
                onCategoryChipClick = {},
                onWordCardClick = {},
                onDeleteWordClick = {},
                onAddWordClick = {},
                onEditCategoriesClick = {},
            )
        }
    }
}

@Preview(
    name = "Words content — light",
    widthDp = WORDS_PREVIEW_WIDTH_DP,
    heightDp = WORDS_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun WordsContentPreviewLight() {
    WordsPreviewTheme(dark = false) {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            WordsContent(
                content = previewWordsReadyContent(),
                onSearchQueryChange = {},
                onCategoryChipClick = {},
                onWordCardClick = {},
                onDeleteWordClick = {},
                onAddWordClick = {},
                onEditCategoriesClick = {},
            )
        }
    }
}

private fun previewWordsReadyContent(): WordsReadyContent {
    val words = listOf(
        WordsListWord("2", "memory", "hafıza", "c1", "Time"),
        WordsListWord("3", "practice", "pratik", "c2", "Work"),
        WordsListWord("1", "world", "dünya", "c1", "Time"),
    )
    return WordsReadyContent(
        allWords = words,
        visibleWords = words,
        searchQuery = "",
        categories = listOf(
            WordsCategoryOption("c1", "Time"),
            WordsCategoryOption("c2", "Work"),
            WordsCategoryOption("c3", "Travel"),
        ),
        categoryFilter = LibraryCategoryFilter.All,
    )
}
