package com.example.wordpracticeapp.presentation.practicewriting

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileCheckIcon
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileCrossIcon
import com.example.wordpracticeapp.presentation.components.foundation.rememberImeSafeTextFieldValue
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.practiceChallengeModeLabel
import com.example.wordpracticeapp.presentation.i18n.practiceGameplayProgressLabel
import com.example.wordpracticeapp.presentation.i18n.practiceGameplayTranslatePrompt
import com.example.wordpracticeapp.presentation.i18n.practiceGameplayTypePlaceholder
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_HEIGHT_DP
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_WIDTH_DP
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeAnswerOutcome
import com.example.wordpracticeapp.presentation.practice.gameplay.WordPracticeGameplayFooter
import com.example.wordpracticeapp.presentation.practice.gameplay.WordPracticeGameplayHeader
import com.example.wordpracticeapp.presentation.practice.gameplay.WordPracticeGameplayHintIcon
import com.example.wordpracticeapp.presentation.practicewriting.viewmodel.PracticeWritingQuestion
import com.example.wordpracticeapp.presentation.practicewriting.viewmodel.PracticeWritingReadyContent
import com.example.wordpracticeapp.presentation.practicewriting.viewmodel.latestOutcome
import com.example.wordpracticeapp.presentation.root.screenHeaderTop
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.searchField
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun PracticeWritingContent(
    content: PracticeWritingReadyContent,
    onBackClick: () -> Unit,
    onAnswerChanged: (String) -> Unit,
    onHintClick: () -> Unit,
    onCheckClick: () -> Unit,
    onNextClick: () -> Unit,
    onFinishClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val question = content.currentQuestion
    val total = content.questions.size
    val currentNumber = content.currentIndex + 1
    val outcome = content.latestOutcome()
    val showNext = content.graded || content.usedFullHint
    val buttonLabel = when {
        !showNext -> strings.practiceGameplayCheckLabel
        content.isLastQuestion -> strings.practiceGameplayFinishPracticeLabel
        else -> strings.practiceGameplayNextLabel
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg),
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
        ) {
        WordPracticeGameplayHeader(
            title = strings.practiceChallengeModeLabel(PracticeChallengeMode.Writing),
            progress = if (total == 0) 0f else currentNumber.toFloat() / total.toFloat(),
            progressLabel = strings.practiceGameplayProgressLabel(currentNumber, total),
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
            PracticeWritingPromptCard(
                promptLabel = strings.practiceGameplayTranslatePrompt(content.languageDirection),
                promptText = question.promptText,
                categoryName = question.categoryName,
            )
            when {
                content.graded && outcome == PracticeAnswerOutcome.Correct -> {
                    PracticeWritingFeedbackField(
                        value = content.typedAnswer,
                        correct = true,
                    )
                }
                // Full hint: locked gray field; scored as Not answered (no mastery).
                content.graded &&
                    outcome == PracticeAnswerOutcome.NotAnswered &&
                    content.usedFullHint -> {
                    PracticeWritingHintLockedField(value = content.typedAnswer)
                }
                content.graded && outcome == PracticeAnswerOutcome.Wrong -> {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
                    ) {
                        PracticeWritingFeedbackField(
                            value = content.typedAnswer,
                            correct = false,
                        )
                        PracticeWritingCorrectAnswerCard(answer = question.answerText)
                    }
                }
                content.graded && outcome == PracticeAnswerOutcome.NotAnswered -> {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
                    ) {
                        PracticeWritingNotAnsweredField()
                        PracticeWritingCorrectAnswerCard(answer = question.answerText)
                    }
                }
                else -> {
                    PracticeWritingAnswerField(
                        value = content.typedAnswer,
                        placeholder = strings.practiceGameplayTypePlaceholder(content.languageDirection),
                        hintEnabled = !content.usedFullHint && !content.graded,
                        onValueChange = onAnswerChanged,
                        onHintClick = onHintClick,
                    )
                }
            }
        }
        }
        WordPracticeGameplayFooter(
            buttonLabel = buttonLabel,
            showArrow = showNext && !content.isLastQuestion,
            onClick = {
                when {
                    !showNext -> onCheckClick()
                    content.isLastQuestion -> onFinishClick()
                    else -> onNextClick()
                }
            },
        )
    }
}

@Composable
private fun PracticeWritingPromptCard(
    promptLabel: String,
    promptText: String,
    categoryName: String?,
) {
    val colors = WordPracticeTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(WordPracticeRadii.wordCard))
            .background(colors.heroBg)
            .padding(WordPracticeSpacing.space5),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = promptLabel,
                style = WordPracticeTypography.homeWotdEyebrow,
            )
            if (!categoryName.isNullOrBlank()) {
                Text(
                    text = categoryName,
                    style = WordPracticeTypography.wordCardCategory,
                    color = colors.heroText,
                    modifier = Modifier
                        .clip(RoundedCornerShape(WordPracticeRadii.pill))
                        .background(colors.heroChip)
                        .padding(
                            horizontal = WordPracticeSpacing.space3,
                            vertical = WordPracticeSpacing.space1,
                        ),
                )
            }
        }
        Text(
            text = promptText,
            style = WordPracticeTypography.homeWotdTerm,
        )
    }
}

@Composable
private fun PracticeWritingAnswerField(
    value: String,
    placeholder: String,
    hintEnabled: Boolean,
    onValueChange: (String) -> Unit,
    onHintClick: () -> Unit,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.lg)
    val interactionSource = remember { MutableInteractionSource() }
    val answerTextStyle = WordPracticeTypography.fieldInput
    val (fieldValue, onFieldValueChange) = rememberImeSafeTextFieldValue(value, onValueChange)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .searchField()
            .background(colors.surface, shape)
            .border(WordPracticeDimens.fieldBorderWidth, colors.border, shape)
            .padding(WordPracticeSpacing.space4),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
    ) {
        Text(
            text = strings.practiceGameplayYourAnswerEyebrow,
            style = WordPracticeTypography.homeWotdEyebrow,
            color = colors.text2,
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.CenterStart) {
                if (fieldValue.text.isEmpty()) {
                    Text(
                        text = placeholder,
                        style = answerTextStyle,
                        color = colors.text2,
                    )
                }
                BasicTextField(
                    value = fieldValue,
                    onValueChange = onFieldValueChange,
                    singleLine = true,
                    textStyle = answerTextStyle.copy(color = colors.text1),
                    cursorBrush = SolidColor(colors.primary),
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.None,
                        autoCorrectEnabled = false,
                        keyboardType = KeyboardType.Text,
                        imeAction = ImeAction.Done,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            Box(
                modifier = Modifier
                    .size(WordPracticeDimens.touchMin)
                    .semantics { contentDescription = strings.practiceGameplayHintContentDescription }
                    .clickable(
                        enabled = hintEnabled,
                        interactionSource = interactionSource,
                        indication = null,
                        role = Role.Button,
                        onClick = onHintClick,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    modifier = Modifier
                        .size(WordPracticeDimens.practiceGameplayHintButtonSize)
                        .clip(CircleShape)
                        .background(colors.primaryContainer),
                    contentAlignment = Alignment.Center,
                ) {
                    WordPracticeGameplayHintIcon(
                        tint = colors.primary,
                    )
                }
            }
        }
    }
}

@Composable
private fun PracticeWritingHintLockedField(value: String) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.lg)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.surfaceAlt, shape)
            .border(WordPracticeDimens.fieldBorderWidth, colors.border, shape)
            .padding(WordPracticeSpacing.space4),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
    ) {
        Text(
            text = strings.practiceGameplayYourAnswerEyebrow,
            style = WordPracticeTypography.homeWotdEyebrow,
            color = colors.text3,
        )
        Text(
            text = value,
            style = WordPracticeTypography.homeSectionTitle,
            color = colors.text3,
        )
    }
}

@Composable
private fun PracticeWritingFeedbackField(
    value: String,
    correct: Boolean,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.lg)
    val background = if (correct) colors.successContainer else colors.favoriteContainer
    val accent = if (correct) colors.success else colors.favorite
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(background, shape)
            .border(WordPracticeDimens.fieldBorderWidth, accent, shape)
            .padding(WordPracticeSpacing.space4),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
    ) {
        Text(
            text = strings.practiceGameplayYourAnswerEyebrow,
            style = WordPracticeTypography.homeWotdEyebrow,
            color = accent,
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
        ) {
            Text(
                text = value,
                style = WordPracticeTypography.homeSectionTitle,
                color = accent,
                modifier = Modifier.weight(1f),
            )
            Box(
                modifier = Modifier
                    .size(WordPracticeDimens.practiceGameplayOptionIconSize)
                    .clip(CircleShape)
                    .background(accent),
                contentAlignment = Alignment.Center,
            ) {
                if (correct) {
                    WordPracticeProfileCheckIcon(
                        tint = colors.onPrimary,
                        modifier = Modifier.size(WordPracticeDimens.filterCardsRadioCheckSize),
                    )
                } else {
                    WordPracticeProfileCrossIcon(
                        tint = colors.onPrimary,
                        modifier = Modifier.size(WordPracticeDimens.filterCardsRadioCheckSize),
                    )
                }
            }
        }
    }
}

@Composable
private fun PracticeWritingNotAnsweredField() {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.lg)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(colors.surfaceAlt, shape)
            .border(WordPracticeDimens.fieldBorderWidth, colors.border, shape)
            .padding(WordPracticeSpacing.space4),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
    ) {
        Text(
            text = strings.practiceGameplayYourAnswerEyebrow,
            style = WordPracticeTypography.homeWotdEyebrow,
            color = colors.text2,
        )
        Text(
            text = strings.practiceGameplayUnansweredLabel,
            style = WordPracticeTypography.homeSectionTitle,
            color = colors.text2,
        )
    }
}

@Composable
private fun PracticeWritingCorrectAnswerCard(answer: String) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.lg)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(colors.successContainer)
            .border(WordPracticeDimens.fieldBorderWidth, colors.success, shape)
            .padding(WordPracticeSpacing.space4),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space1),
    ) {
        Text(
            text = strings.practiceGameplayCorrectAnswerEyebrow,
            style = WordPracticeTypography.homeWotdEyebrow,
            color = colors.success,
        )
        Text(
            text = answer,
            style = WordPracticeTypography.homeSectionTitle,
            color = colors.success,
        )
    }
}

@Preview(
    name = "Writing empty — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
internal fun PracticeWritingContentEmptyPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeWritingContent(
            content = previewWritingContent(),
            onBackClick = {},
            onAnswerChanged = {},
            onHintClick = {},
            onCheckClick = {},
            onNextClick = {},
            onFinishClick = {},
        )
    }
}

@Preview(
    name = "Writing correct — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
internal fun PracticeWritingContentCorrectPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeWritingContent(
            content = previewWritingContent(
                typedAnswer = "dirençli",
                graded = true,
                outcomes = listOf(PracticeAnswerOutcome.Correct),
            ),
            onBackClick = {},
            onAnswerChanged = {},
            onHintClick = {},
            onCheckClick = {},
            onNextClick = {},
            onFinishClick = {},
        )
    }
}

@Preview(
    name = "Writing wrong — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
internal fun PracticeWritingContentWrongPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeWritingContent(
            content = previewWritingContent(
                typedAnswer = "direnç",
                graded = true,
                outcomes = listOf(PracticeAnswerOutcome.Wrong),
            ),
            onBackClick = {},
            onAnswerChanged = {},
            onHintClick = {},
            onCheckClick = {},
            onNextClick = {},
            onFinishClick = {},
        )
    }
}

@Preview(
    name = "Writing not answered — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
internal fun PracticeWritingContentNotAnsweredPreview() {
    PracticePreviewTheme(dark = false) {
        PracticeWritingContent(
            content = previewWritingContent(
                graded = true,
                outcomes = listOf(PracticeAnswerOutcome.NotAnswered),
            ),
            onBackClick = {},
            onAnswerChanged = {},
            onHintClick = {},
            onCheckClick = {},
            onNextClick = {},
            onFinishClick = {},
        )
    }
}

private fun previewWritingContent(
    typedAnswer: String = "",
    graded: Boolean = false,
    outcomes: List<PracticeAnswerOutcome> = emptyList(),
) = PracticeWritingReadyContent(
    languageDirection = PracticeLanguageDirection.WordToTranslation,
    questions = listOf(
        PracticeWritingQuestion(
            wordId = "1",
            promptText = "Resilient",
            answerText = "dirençli",
            categoryName = "Personality",
        ),
    ) + List(9) { index ->
        PracticeWritingQuestion(
            wordId = "${index + 2}",
            promptText = "Word ${index + 2}",
            answerText = "cevap",
            categoryName = null,
        )
    },
    currentIndex = 3,
    typedAnswer = typedAnswer,
    graded = graded,
    outcomes = outcomes,
)
