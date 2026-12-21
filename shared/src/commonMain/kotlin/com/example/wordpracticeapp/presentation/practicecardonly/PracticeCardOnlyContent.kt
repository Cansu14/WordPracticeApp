package com.example.wordpracticeapp.presentation.practicecardonly

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.practiceChallengeModeLabel
import com.example.wordpracticeapp.presentation.i18n.practiceGameplayAnswerKindLabel
import com.example.wordpracticeapp.presentation.i18n.practiceGameplayPromptKindLabel
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_HEIGHT_DP
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_WIDTH_DP
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.practice.gameplay.WordPracticeGameplayFooter
import com.example.wordpracticeapp.presentation.practice.gameplay.WordPracticeGameplayHeader
import com.example.wordpracticeapp.presentation.practice.gameplay.WordPracticeQuestionIndexBadge
import com.example.wordpracticeapp.presentation.practicecardonly.viewmodel.PracticeCardOnlyCard
import com.example.wordpracticeapp.presentation.practicecardonly.viewmodel.PracticeCardOnlyReadyContent
import com.example.wordpracticeapp.presentation.practicecardonly.viewmodel.isLastPage
import com.example.wordpracticeapp.presentation.practicecardonly.viewmodel.pageCards
import com.example.wordpracticeapp.presentation.practicecardonly.viewmodel.progressCurrent
import com.example.wordpracticeapp.presentation.root.screenHeaderTop
import com.example.wordpracticeapp.domain.practice.PRACTICE_CARD_ONLY_PAGE_SIZE
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.wordCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun PracticeCardOnlyContent(
    content: PracticeCardOnlyReadyContent,
    onBackClick: () -> Unit,
    onRevealClick: (String) -> Unit,
    onNextPageClick: () -> Unit,
    onFinishClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val total = content.cards.size
    val lastPage = content.isLastPage()
    val progressCurrent = content.progressCurrent()
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg)
            .verticalScroll(rememberScrollState()),
    ) {
        WordPracticeGameplayHeader(
            title = strings.practiceChallengeModeLabel(PracticeChallengeMode.CardOnly),
            progress = if (total == 0) 0f else progressCurrent.toFloat() / total.toFloat(),
            onBackClick = onBackClick,
            modifier = Modifier
                .padding(horizontal = WordPracticeDimens.screenHorizontal)
                .padding(top = screenHeaderTop(WordPracticeDimens.editCategoriesHeaderTop)),
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = WordPracticeDimens.screenHorizontal)
                .padding(vertical = WordPracticeSpacing.space4),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space4),
        ) {
            content.pageCards().forEachIndexed { offset, card ->
                val displayIndex =
                    content.pageIndex * PRACTICE_CARD_ONLY_PAGE_SIZE + offset + 1
                PracticeCardOnlyCardItem(
                    displayIndex = displayIndex,
                    card = card,
                    promptKind = strings.practiceGameplayPromptKindLabel(content.languageDirection),
                    answerKind = strings.practiceGameplayAnswerKindLabel(content.languageDirection),
                    onRevealClick = { onRevealClick(card.wordId) },
                )
            }
        }
        WordPracticeGameplayFooter(
            buttonLabel = if (lastPage) {
                strings.practiceGameplayFinishPracticeLabel
            } else {
                strings.practiceGameplayNextPageLabel
            },
            showArrow = !lastPage,
            onClick = {
                if (lastPage) onFinishClick() else onNextPageClick()
            },
        )
    }
}

@Composable
private fun PracticeCardOnlyCardItem(
    displayIndex: Int,
    card: PracticeCardOnlyCard,
    promptKind: String,
    answerKind: String,
    onRevealClick: () -> Unit,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wordCard()
            .clip(RoundedCornerShape(WordPracticeRadii.wordCard))
            .background(colors.surface)
            .padding(WordPracticeSpacing.space4),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            WordPracticeQuestionIndexBadge(index = displayIndex)
            Text(
                text = promptKind,
                style = WordPracticeTypography.homeWotdEyebrow,
                color = colors.text2,
                modifier = Modifier.weight(1f),
            )
            if (!card.categoryName.isNullOrBlank()) {
                Text(
                    text = card.categoryName,
                    style = WordPracticeTypography.wordCardCategory,
                    color = colors.onPrimaryContainer,
                    modifier = Modifier
                        .clip(RoundedCornerShape(WordPracticeRadii.pill))
                        .background(colors.primaryContainer)
                        .padding(
                            horizontal = WordPracticeSpacing.space3,
                            vertical = WordPracticeSpacing.space1,
                        ),
                )
            }
        }
        Text(
            text = card.promptText,
            style = WordPracticeTypography.homeSectionTitle,
        )
        HorizontalDivider(color = colors.border)
        Text(
            text = answerKind,
            style = WordPracticeTypography.homeWotdEyebrow,
            color = colors.text2,
        )
        if (card.revealed) {
            Text(
                text = card.answerText,
                style = WordPracticeTypography.homeSectionTitle,
                color = colors.primary,
            )
        } else {
            val revealShape = RoundedCornerShape(WordPracticeRadii.lg)
            val dashColor = colors.primary.copy(alpha = 0.45f)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = WordPracticeDimens.practiceGameplayCardRevealMinHeight)
                    .drawBehind {
                        val strokeWidth = WordPracticeDimens.fieldBorderWidth.toPx()
                        val inset = strokeWidth / 2f
                        val stroke = Stroke(
                            width = strokeWidth,
                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 10f), 0f),
                        )
                        drawRoundRect(
                            color = dashColor,
                            topLeft = androidx.compose.ui.geometry.Offset(inset, inset),
                            size = androidx.compose.ui.geometry.Size(
                                size.width - strokeWidth,
                                size.height - strokeWidth,
                            ),
                            style = stroke,
                            cornerRadius = CornerRadius(WordPracticeRadii.lg.toPx()),
                        )
                    }
                    .background(colors.surfaceAlt, revealShape)
                    .clickable(role = Role.Button, onClick = onRevealClick),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = strings.practiceGameplayTapToRevealLabel,
                    style = WordPracticeTypography.fieldLabel,
                    color = colors.text2,
                )
            }
        }
    }
}

@Preview(
    name = "Card only front — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
internal fun PracticeCardOnlyContentFrontPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeCardOnlyContent(
            content = previewCardOnlyContent(revealedIds = emptySet()),
            onBackClick = {},
            onRevealClick = {},
            onNextPageClick = {},
            onFinishClick = {},
        )
    }
}

@Preview(
    name = "Card only revealed — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
internal fun PracticeCardOnlyContentRevealedPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeCardOnlyContent(
            content = previewCardOnlyContent(revealedIds = setOf("1", "2")),
            onBackClick = {},
            onRevealClick = {},
            onNextPageClick = {},
            onFinishClick = {},
        )
    }
}

private fun previewCardOnlyContent(revealedIds: Set<String>) = PracticeCardOnlyReadyContent(
    languageDirection = PracticeLanguageDirection.WordToTranslation,
    cards = listOf(
        PracticeCardOnlyCard("1", "Eloquent", "belagatli", "Communication", "1" in revealedIds),
        PracticeCardOnlyCard("2", "Ephemeral", "geçici", "Time", "2" in revealedIds),
        PracticeCardOnlyCard("3", "Gratitude", "minnet", "Emotions", "3" in revealedIds),
    ),
)
