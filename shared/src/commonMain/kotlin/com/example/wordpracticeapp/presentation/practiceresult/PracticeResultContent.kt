package com.example.wordpracticeapp.presentation.practiceresult

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeSessionResult
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileCheckIcon
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileCrossIcon
import com.example.wordpracticeapp.presentation.components.foundation.wordPracticePressScale
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.practiceResultModeSubtitle
import com.example.wordpracticeapp.presentation.i18n.practiceResultPercentLabel
import com.example.wordpracticeapp.presentation.i18n.practiceResultScoreTotalSuffixLabel
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_HEIGHT_DP
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_WIDTH_DP
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.practice.gameplay.WordPracticeGameplayDashIcon
import com.example.wordpracticeapp.presentation.practice.gameplay.WordPracticeGameplayRestartIcon
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.softCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun PracticeResultScoredContent(
    result: PracticeSessionResult.Scored,
    onRestartClick: () -> Unit,
    onDoneClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(WordPracticeSpacing.space5),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1)) {
            Text(
                text = strings.practiceResultCompleteTitle,
                style = WordPracticeTypography.homeSectionTitle,
            )
            Text(
                text = strings.practiceResultModeSubtitle(result.challengeMode, result.totalCount),
                style = WordPracticeTypography.loginSubtitle,
                color = colors.text2,
            )
        }
        PracticeResultScoreHero(
            percent = result.percentCorrect,
            correctCount = result.correctCount,
            totalCount = result.totalCount,
        )
        PracticeResultStatRow(
            label = strings.practiceGameplayCorrectLabel,
            count = result.correctCount,
            tone = PracticeResultStatTone.Correct,
        )
        PracticeResultStatRow(
            label = strings.practiceGameplayWrongLabel,
            count = result.wrongCount,
            tone = PracticeResultStatTone.Wrong,
        )
        PracticeResultStatRow(
            label = strings.practiceResultNotAnsweredLabel,
            count = result.notAnsweredCount,
            tone = PracticeResultStatTone.NotAnswered,
        )
        PracticeResultActions(
            onRestartClick = onRestartClick,
            onDoneClick = onDoneClick,
        )
    }
}

@Composable
fun PracticeResultCardOnlyContent(
    result: PracticeSessionResult.CardOnlySummary,
    onRestartClick: () -> Unit,
    onDoneClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(WordPracticeSpacing.space5),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1)) {
            Text(
                text = strings.practiceResultCompleteTitle,
                style = WordPracticeTypography.homeSectionTitle,
            )
            Text(
                text = strings.practiceResultModeSubtitle(
                    result.challengeMode,
                    result.cardsPracticed,
                ),
                style = WordPracticeTypography.loginSubtitle,
                color = colors.text2,
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(WordPracticeRadii.wordCard))
                .background(colors.primaryContainer)
                .padding(WordPracticeSpacing.space4),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
        ) {
            Text(
                text = result.cardsPracticed.toString(),
                style = WordPracticeTypography.practiceResultScoreCorrect,
                color = colors.onPrimaryContainer,
            )
            Text(
                text = strings.practiceResultCardsPracticedLabel,
                style = WordPracticeTypography.loginSubtitle,
                color = colors.onPrimaryContainer,
            )
        }
        PracticeResultActions(
            onRestartClick = onRestartClick,
            onDoneClick = onDoneClick,
        )
    }
}

@Composable
private fun PracticeResultScoreHero(
    percent: Int,
    correctCount: Int,
    totalCount: Int,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(WordPracticeRadii.wordCard))
            .background(colors.primaryContainer)
            .padding(WordPracticeSpacing.space4),
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space4),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        PracticeResultPercentRing(
            percent = percent,
            modifier = Modifier.size(WordPracticeDimens.practiceResultDialogRingSize),
        )
        Column(verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1)) {
            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = correctCount.toString(),
                    style = WordPracticeTypography.practiceResultScoreCorrect,
                )
                Text(
                    text = strings.practiceResultScoreTotalSuffixLabel(totalCount),
                    style = WordPracticeTypography.practiceResultScoreTotal,
                    modifier = Modifier.padding(bottom = WordPracticeSpacing.space1),
                )
            }
            Text(
                text = strings.practiceResultCorrectAnswersLabel,
                style = WordPracticeTypography.loginSubtitle,
                color = colors.text2,
            )
        }
    }
}

@Composable
private fun PracticeResultPercentRing(
    percent: Int,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val strokeWidth = WordPracticeDimens.practiceGameplayResultRingStroke
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = strokeWidth.toPx()
            val diameter = size.minDimension - stroke
            val topLeft = androidx.compose.ui.geometry.Offset(stroke / 2f, stroke / 2f)
            val arcSize = androidx.compose.ui.geometry.Size(diameter, diameter)
            drawArc(
                color = colors.surface,
                startAngle = 0f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = stroke),
            )
            drawArc(
                color = colors.primary,
                startAngle = -90f,
                sweepAngle = 360f * (percent.coerceIn(0, 100) / 100f),
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Round),
            )
        }
        Text(
            text = strings.practiceResultPercentLabel(percent),
            style = WordPracticeTypography.practiceResultPercentRing,
        )
    }
}

private enum class PracticeResultStatTone {
    Correct,
    Wrong,
    NotAnswered,
}

@Composable
private fun PracticeResultStatRow(
    label: String,
    count: Int,
    tone: PracticeResultStatTone,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    val accent = when (tone) {
        PracticeResultStatTone.Correct -> colors.success
        PracticeResultStatTone.Wrong -> colors.favorite
        PracticeResultStatTone.NotAnswered -> colors.text2
    }
    val iconBackground = when (tone) {
        PracticeResultStatTone.Correct -> colors.successContainer
        PracticeResultStatTone.Wrong -> colors.favoriteContainer
        PracticeResultStatTone.NotAnswered -> colors.surfaceAlt
    }
    val rowBackground = when (tone) {
        PracticeResultStatTone.Correct -> colors.successContainer
        PracticeResultStatTone.Wrong -> colors.favoriteContainer
        PracticeResultStatTone.NotAnswered -> colors.surfaceAlt
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .softCard()
            .background(rowBackground, shape)
            .border(WordPracticeDimens.fieldBorderWidth, accent, shape)
            .padding(
                horizontal = WordPracticeSpacing.space4,
                vertical = WordPracticeSpacing.space3,
            ),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Box(
            modifier = Modifier
                .size(WordPracticeDimens.practiceGameplayResultStatIconCircle)
                .clip(CircleShape)
                .background(iconBackground),
            contentAlignment = Alignment.Center,
        ) {
            when (tone) {
                PracticeResultStatTone.Correct -> WordPracticeProfileCheckIcon(
                    tint = accent,
                    modifier = Modifier.size(WordPracticeDimens.practiceGameplayStatusIconSize),
                )
                PracticeResultStatTone.Wrong -> WordPracticeProfileCrossIcon(
                    tint = accent,
                    modifier = Modifier.size(WordPracticeDimens.practiceGameplayStatusIconSize),
                )
                PracticeResultStatTone.NotAnswered -> WordPracticeGameplayDashIcon(
                    tint = accent,
                )
            }
        }
        Text(
            text = label,
            style = WordPracticeTypography.practiceResultStatLabel,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = count.toString(),
            style = WordPracticeTypography.practiceResultStatCount,
        )
    }
}

@Composable
private fun PracticeResultActions(
    onRestartClick: () -> Unit,
    onDoneClick: () -> Unit,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val interactionSource = remember { MutableInteractionSource() }
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(
            modifier = Modifier
                .weight(1f)
                .heightIn(min = WordPracticeDimens.touchMin)
                .height(WordPracticeDimens.butterButtonHeight)
                .wordPracticePressScale(interactionSource)
                .clip(shape)
                .border(WordPracticeDimens.fieldBorderWidth, colors.primary, shape)
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    role = Role.Button,
                    onClick = onRestartClick,
                ),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            WordPracticeGameplayRestartIcon(tint = colors.primary)
            Text(
                text = strings.practiceResultRestartLabel,
                style = WordPracticeTypography.buttonButter,
                color = colors.primary,
                modifier = Modifier.padding(start = WordPracticeSpacing.space2),
            )
        }
        WordPracticeButterButton(
            text = strings.practiceResultDoneLabel,
            onClick = onDoneClick,
            modifier = Modifier.weight(1f),
            prominentShadow = true,
        )
    }
}

@Preview(
    name = "Practice result scored — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
internal fun PracticeResultScoredContentPreview() {
    PracticePreviewTheme(dark = false) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(WordPracticeTheme.colors.sheetScrim),
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = WordPracticeDimens.practiceResultDialogHorizontalMargin)
                    .clip(RoundedCornerShape(WordPracticeRadii.xl))
                    .background(WordPracticeTheme.colors.surface),
            ) {
                PracticeResultScoredContent(
                    result = PracticeSessionResult.Scored(
                        challengeMode = PracticeChallengeMode.MultipleChoice,
                        correctCount = 15,
                        wrongCount = 7,
                        notAnsweredCount = 4,
                        totalCount = 26,
                    ),
                    onRestartClick = {},
                    onDoneClick = {},
                )
            }
        }
    }
}

@Preview(
    name = "Practice result card only — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
internal fun PracticeResultCardOnlyContentPreview() {
    PracticePreviewTheme(dark = false) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(WordPracticeTheme.colors.sheetScrim),
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = WordPracticeDimens.practiceResultDialogHorizontalMargin)
                    .clip(RoundedCornerShape(WordPracticeRadii.xl))
                    .background(WordPracticeTheme.colors.surface),
            ) {
                PracticeResultCardOnlyContent(
                    result = PracticeSessionResult.CardOnlySummary(cardsPracticed = 10),
                    onRestartClick = {},
                    onDoneClick = {},
                )
            }
        }
    }
}
