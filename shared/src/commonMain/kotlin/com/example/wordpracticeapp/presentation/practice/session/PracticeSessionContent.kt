package com.example.wordpracticeapp.presentation.practice.session

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.practice.PracticeSessionConfig
import com.example.wordpracticeapp.domain.practice.PracticeSessionLaunch
import com.example.wordpracticeapp.domain.words.LibraryCategory
import com.example.wordpracticeapp.domain.words.LibraryCategoryFilter
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBackButton
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.practiceCardCountLabel
import com.example.wordpracticeapp.presentation.i18n.practiceChallengeModeLabel
import com.example.wordpracticeapp.presentation.i18n.practiceLanguageDirectionSegmentLabel
import com.example.wordpracticeapp.presentation.i18n.practiceSessionCategorySummary
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_HEIGHT_DP
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_WIDTH_DP
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun PracticeSessionContent(
    launch: PracticeSessionLaunch,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val horizontal = WordPracticeDimens.screenHorizontal
    val headerTop = WordPracticeDimens.editCategoriesHeaderTop
    val config = launch.sessionConfig
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg),
    ) {
        WordPracticeScreenBackButton(
            contentDescription = strings.navigateBackContentDescription,
            onClick = onBackClick,
            modifier = Modifier
                .padding(horizontal = horizontal)
                .padding(top = headerTop),
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = horizontal)
                .padding(
                    top = headerTop + WordPracticeDimens.screenBackButtonTouchSize + WordPracticeSpacing.space3,
                    bottom = WordPracticeSpacing.space5,
                ),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space4),
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1)) {
                Text(
                    text = strings.practiceSessionStubTitle,
                    style = WordPracticeTypography.loginTitle,
                )
                Text(
                    text = strings.practiceSessionStubSubtitle,
                    style = WordPracticeTypography.loginSubtitle,
                    color = colors.text2,
                )
            }
            PracticeSessionSummaryBlock(
                title = strings.practiceFilterCardsLanguageDirectionTitle,
                value = strings.practiceLanguageDirectionSegmentLabel(config.languageDirection),
            )
            PracticeSessionSummaryBlock(
                title = strings.practiceFilterCardsChallengeModeTitle,
                value = strings.practiceChallengeModeLabel(config.challengeMode),
            )
            PracticeSessionSummaryBlock(
                title = strings.practiceFilterCardsNumberOfCardsTitle,
                value = strings.practiceCardCountLabel(config.cardCount),
            )
            PracticeSessionSummaryBlock(
                title = strings.practiceChooseCategoryTitle,
                value = strings.practiceSessionCategorySummary(
                    launch.categoryFilter,
                    launch.categoryCatalog,
                ),
            )
        }
    }
}

@Composable
private fun PracticeSessionSummaryBlock(
    title: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1),
    ) {
        Text(
            text = title,
            style = WordPracticeTypography.homePracticeTitle,
        )
        Text(
            text = value,
            style = WordPracticeTypography.editCategoriesRowName,
            color = colors.text2,
        )
    }
}

@Preview(
    name = "Practice session stub — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
internal fun PracticeSessionContentPreviewLight() {
    PracticePreviewTheme(dark = false) {
        PracticeSessionContent(
            launch = PracticeSessionLaunch(
                sessionConfig = PracticeSessionConfig.Default,
                categoryFilter = LibraryCategoryFilter.All,
                categoryCatalog = listOf(
                    LibraryCategory(id = "1", name = "Time"),
                    LibraryCategory(id = "2", name = "Travel"),
                ),
            ),
            onBackClick = {},
        )
    }
}