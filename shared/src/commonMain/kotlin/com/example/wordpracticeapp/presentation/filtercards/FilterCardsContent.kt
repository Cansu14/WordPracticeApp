package com.example.wordpracticeapp.presentation.filtercards

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.practice.PracticeCardCount
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.domain.practice.PracticeSessionConfig
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBackButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSimpleErrorBanner
import com.example.wordpracticeapp.presentation.i18n.filterCardsErrorMessage
import com.example.wordpracticeapp.presentation.filtercards.composable.FilterCardsCardCountSection
import com.example.wordpracticeapp.presentation.filtercards.composable.FilterCardsChallengeModeSection
import com.example.wordpracticeapp.presentation.filtercards.composable.FilterCardsLanguageDirectionSection
import com.example.wordpracticeapp.presentation.filtercards.viewmodel.FilterCardsReadyContent
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun FilterCardsContent(
    content: FilterCardsReadyContent,
    onBackClick: () -> Unit,
    onLanguageDirectionSelected: (PracticeLanguageDirection) -> Unit,
    onChallengeModeSelected: (PracticeChallengeMode) -> Unit,
    onCardCountSelected: (PracticeCardCount) -> Unit,
    onApplyFiltersClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val horizontal = WordPracticeDimens.screenHorizontal
    val headerTop = WordPracticeDimens.editCategoriesHeaderTop
    val bodyTopInset =
        headerTop + WordPracticeDimens.screenBackButtonTouchSize + WordPracticeSpacing.space3
    val footerBottom = WordPracticeDimens.filterCardsFooterBottom
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg),
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = horizontal)
                    .padding(top = bodyTopInset),
                verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space5),
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1),
                ) {
                    Text(
                        text = strings.practiceFilterCardsScreenTitle,
                        style = WordPracticeTypography.loginTitle,
                    )
                    Text(
                        text = strings.practiceFilterCardsScreenSubtitle,
                        style = WordPracticeTypography.loginSubtitle,
                        color = colors.text2,
                    )
                }
                FilterCardsLanguageDirectionSection(
                    sessionConfig = content.sessionConfig,
                    onDirectionSelected = onLanguageDirectionSelected,
                )
                FilterCardsChallengeModeSection(
                    selectedMode = content.sessionConfig.challengeMode,
                    onModeSelected = onChallengeModeSelected,
                )
                FilterCardsCardCountSection(
                    selectedCount = content.sessionConfig.cardCount,
                    onCountSelected = onCardCountSelected,
                )
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colors.bg)
                    .navigationBarsPadding()
                    .padding(horizontal = horizontal)
                    .padding(bottom = footerBottom),
                verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
            ) {
                content.actionError?.let { error ->
                    WordPracticeSimpleErrorBanner(message = strings.filterCardsErrorMessage(error))
                }
                WordPracticeButterButton(
                    text = strings.practiceFilterCardsApplyLabel,
                    onClick = onApplyFiltersClick,
                    prominentShadow = true,
                )
            }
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

@Preview(
    name = "Filter cards — light",
    widthDp = FILTER_CARDS_PREVIEW_WIDTH_DP,
    heightDp = FILTER_CARDS_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
internal fun FilterCardsContentPreviewLight() {
    FilterCardsPreviewTheme(dark = false) {
        FilterCardsContent(
            content = FilterCardsReadyContent(
                sessionConfig = PracticeSessionConfig.Default,
            ),
            onBackClick = {},
            onLanguageDirectionSelected = {},
            onChallengeModeSelected = {},
            onCardCountSelected = {},
            onApplyFiltersClick = {},
        )
    }
}

@Preview(
    name = "Filter cards — dark",
    widthDp = FILTER_CARDS_PREVIEW_WIDTH_DP,
    heightDp = FILTER_CARDS_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
internal fun FilterCardsContentPreviewDark() {
    FilterCardsPreviewTheme(dark = true) {
        FilterCardsContent(
            content = FilterCardsReadyContent(
                sessionConfig = PracticeSessionConfig.Default,
            ),
            onBackClick = {},
            onLanguageDirectionSelected = {},
            onChallengeModeSelected = {},
            onCardCountSelected = {},
            onApplyFiltersClick = {},
        )
    }
}