package com.example.wordpracticeapp.presentation.home

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.domain.home.DailyPracticeGoal
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.components.foundation.WordActionError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeActionErrorBanner
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeBottomNav
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTab
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeWordCard
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeRecentWord
import com.example.wordpracticeapp.presentation.home.viewmodel.HomeReadyContent
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.wordTranslationDisplay
import com.example.wordpracticeapp.presentation.i18n.homePracticeRemainingLabel
import com.example.wordpracticeapp.presentation.i18n.homePracticeRingSubLabel
import com.example.wordpracticeapp.presentation.i18n.homeWotdCtaLabel
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeOpacities
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.heroCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.softCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.wotdHeroButton
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography
import kotlin.math.min

@Composable
fun HomeContent(
    content: HomeReadyContent,
    onWotdActionClick: () -> Unit,
    onPracticeSummaryClick: () -> Unit,
    onWordCardClick: (String) -> Unit,
    onDeleteWordClick: (String) -> Unit,
    onBottomTabSelected: (WordPracticeMainTab) -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val goal = DailyPracticeGoal.TARGET_SESSIONS
    val remaining = (goal - content.dailyPracticeCount).coerceAtLeast(0)
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg),
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(
                        top = WordPracticeDimens.homeHeaderTop,
                        start = WordPracticeDimens.screenHorizontal,
                        end = WordPracticeDimens.screenHorizontal,
                        bottom = WordPracticeSpacing.space4,
                    ),
                verticalArrangement = Arrangement.spacedBy(WordPracticeDimens.homeSectionGap),
            ) {
                Text(
                    text = strings.homeHeadline,
                    style = WordPracticeTypography.loginTitle,
                )
                HomeWordOfTheDayCard(
                    term = content.wordOfTheDayTerm,
                    translation = content.wordOfTheDayTranslation,
                    inMyWords = content.wotdInMyWords,
                    actionInFlight = content.wotdToggleInFlight,
                    onActionClick = onWotdActionClick,
                )
                HomePracticeSummaryCard(
                    completedSessions = content.dailyPracticeCount,
                    goalSessions = goal,
                    remainingLabel = strings.homePracticeRemainingLabel(remaining),
                    onClick = onPracticeSummaryClick,
                )
                Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1)) {
                    Text(
                        text = strings.homeRecentlyAddedTitle,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(WordPracticeDimens.touchMin),
                        style = WordPracticeTypography.homeSectionTitle,
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3)) {
                        content.recentWords.forEach { word ->
                            val deleting = content.deletingWordIds.contains(word.id)
                            val cardEnabled = !deleting &&
                                !content.wotdToggleInFlight &&
                                content.setCategoryLaunch == null
                            WordPracticeWordCard(
                                term = word.term,
                                translation = strings.wordTranslationDisplay(word.translation),
                                categoryName = word.categoryName,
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
        WordPracticeBottomNav(
            selectedTab = WordPracticeMainTab.Home,
            onTabSelected = onBottomTabSelected,
        )
    }
}

@Composable
private fun HomeWordOfTheDayCard(
    term: String,
    translation: String,
    inMyWords: Boolean,
    actionInFlight: Boolean,
    onActionClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .heroCard()
            .clip(shape)
            .background(colors.heroBg),
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = 36.dp, y = 44.dp)
                .size(150.dp)
                .clip(CircleShape)
                .background(colors.heroChip.copy(alpha = WordPracticeOpacities.homeHeroChipDecoration)),
        )
        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .offset(x = (-70).dp, y = 14.dp)
                .size(44.dp)
                .clip(CircleShape)
                .background(colors.heroButton.copy(alpha = WordPracticeOpacities.homeHeroButtonDecoration)),
        )
        Column(
            modifier = Modifier.padding(WordPracticeDimens.homeWotdHeroPadding),
        ) {
            Text(
                text = strings.homeWotdEyebrow,
                style = WordPracticeTypography.homeWotdEyebrow,
            )
            Text(
                text = term,
                modifier = Modifier.padding(top = 6.dp),
                style = WordPracticeTypography.homeWotdTerm,
            )
            Text(
                text = translation,
                modifier = Modifier.padding(top = 4.dp),
                style = WordPracticeTypography.homeWotdTranslation,
            )
            Box(
                modifier = Modifier
                    .padding(top = WordPracticeSpacing.space4)
                    .fillMaxWidth()
                    .height(WordPracticeDimens.primaryButtonHeight)
                    .wotdHeroButton()
                    .clip(RoundedCornerShape(WordPracticeRadii.lg))
                    .background(colors.heroButton)
                    .clickable(
                        enabled = !actionInFlight,
                        role = Role.Button,
                        onClick = onActionClick,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                if (actionInFlight) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        color = colors.onHeroButton,
                        strokeWidth = 2.dp,
                    )
                } else {
                    Text(
                        text = strings.homeWotdCtaLabel(inMyWords),
                        style = WordPracticeTypography.homeWotdCtaLabel,
                    )
                }
            }
        }
    }
}

@Composable
private fun HomePracticeSummaryCard(
    completedSessions: Int,
    goalSessions: Int,
    remainingLabel: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val strings = LocalUiStrings.current
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    val progress = min(completedSessions.toFloat() / goalSessions.toFloat(), 1f)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .softCard()
            .clip(shape)
            .background(colors.goalBg)
            .clickable(role = Role.Button, onClick = onClick),
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 30.dp, y = (-34).dp)
                .size(120.dp)
                .clip(CircleShape)
                .background(colors.goalTrack.copy(alpha = WordPracticeOpacities.homeGoalTrackDecoration)),
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(WordPracticeDimens.homePracticeCardPadding),
            horizontalArrangement = Arrangement.spacedBy(18.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            HomePracticeRing(
                completedSessions = completedSessions,
                goalSessions = goalSessions,
                progress = progress,
                ringSubLabel = LocalUiStrings.current.homePracticeRingSubLabel(goalSessions),
                modifier = Modifier.size(WordPracticeDimens.homePracticeRingSize),
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = strings.homePracticeTitle,
                    style = WordPracticeTypography.homePracticeTitle,
                )
                Text(
                    text = remainingLabel,
                    modifier = Modifier.padding(top = 2.dp),
                    style = WordPracticeTypography.fieldHint,
                )
            }
        }
    }
}

@Composable
private fun HomePracticeRing(
    completedSessions: Int,
    goalSessions: Int,
    progress: Float,
    ringSubLabel: String,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val strokeWidthPx = WordPracticeDimens.homePracticeRingStroke
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = strokeWidthPx.toPx()
            val diameter = size.minDimension - stroke
            val topLeft = androidx.compose.ui.geometry.Offset(stroke / 2f, stroke / 2f)
            drawArc(
                color = colors.goalTrack,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = androidx.compose.ui.geometry.Size(diameter, diameter),
                style = Stroke(width = stroke),
            )
            drawArc(
                color = colors.goalRing,
                startAngle = -90f,
                sweepAngle = 360f * progress,
                useCenter = false,
                topLeft = topLeft,
                size = androidx.compose.ui.geometry.Size(diameter, diameter),
                style = Stroke(width = stroke, cap = StrokeCap.Round),
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = completedSessions.toString(),
                style = WordPracticeTypography.homePracticeRingCount,
            )
            Text(
                text = ringSubLabel,
                style = WordPracticeTypography.homePracticeRingCaption,
            )
        }
    }
}

@Preview(
    name = "Home content — light",
    widthDp = HOME_PREVIEW_WIDTH_DP,
    heightDp = HOME_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun HomeContentPreviewLight() {
    HomePreviewTheme(dark = false) {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            HomeContentPreviewBody()
        }
    }
}

@Preview(
    name = "Home content — dark",
    widthDp = HOME_PREVIEW_WIDTH_DP,
    heightDp = HOME_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun HomeContentPreviewDark() {
    HomePreviewTheme(dark = true) {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            HomeContentPreviewBody()
        }
    }
}

@Preview(
    name = "Home WOTD added — light",
    widthDp = HOME_PREVIEW_WIDTH_DP,
    heightDp = HOME_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun HomeContentWotdAddedPreviewLight() {
    HomePreviewTheme(dark = false) {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            HomeContent(
                content = previewHomeReadyContent().copy(wotdInMyWords = true),
                onWotdActionClick = {},
                onPracticeSummaryClick = {},
                onWordCardClick = {},
                onDeleteWordClick = {},
                onBottomTabSelected = {},
            )
        }
    }
}

@Preview(
    name = "Home action error — light",
    widthDp = HOME_PREVIEW_WIDTH_DP,
    heightDp = HOME_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
private fun HomeContentActionErrorPreviewLight() {
    HomePreviewTheme(dark = false) {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            HomeContent(
                content = previewHomeReadyContent().copy(
                    actionError = WordActionError.AddFailed,
                ),
                onWotdActionClick = {},
                onPracticeSummaryClick = {},
                onWordCardClick = {},
                onDeleteWordClick = {},
                onBottomTabSelected = {},
            )
        }
    }
}

@Composable
private fun HomeContentPreviewBody() {
    HomeContent(
        content = previewHomeReadyContent(),
        onWotdActionClick = {},
        onPracticeSummaryClick = {},
        onWordCardClick = {},
        onDeleteWordClick = {},
        onBottomTabSelected = {},
    )
}

internal fun previewHomeReadyContent(): HomeReadyContent = HomeReadyContent(
    dailyPracticeCount = 6,
    wordOfTheDayPoolWordId = "pool-preview",
    wordOfTheDayTerm = "serendipity",
    wordOfTheDayTranslation = "şans eseri güzel keşif",
    wotdInMyWords = false,
    recentWords = listOf(
        HomeRecentWord("1", "Ephemeral", "geçici", "Time"),
        HomeRecentWord("2", "Resilient", "dirençli", "Personality"),
        HomeRecentWord("3", "Meticulous", "titiz", "Personality"),
        HomeRecentWord("4", "Eloquent", "belagatli", "Communication"),
    ),
)