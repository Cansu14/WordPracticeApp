package com.example.wordpracticeapp.presentation.practicemultiplechoice

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.practice.PracticeLanguageDirection
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.practiceChallengeModeLabel
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_HEIGHT_DP
import com.example.wordpracticeapp.presentation.practice.composable.PRACTICE_PREVIEW_WIDTH_DP
import com.example.wordpracticeapp.presentation.practice.composable.PracticePreviewTheme
import com.example.wordpracticeapp.presentation.practice.gameplay.PracticeAnswerOutcome
import com.example.wordpracticeapp.presentation.practice.gameplay.WordPracticeGameplayFooter
import com.example.wordpracticeapp.presentation.practice.gameplay.WordPracticeGameplayHeader
import com.example.wordpracticeapp.presentation.practice.gameplay.WordPracticeGameplayOptionRow
import com.example.wordpracticeapp.presentation.practice.gameplay.WordPracticeGameplayOptionTone
import com.example.wordpracticeapp.presentation.practice.gameplay.WordPracticeGameplayStatusBadge
import com.example.wordpracticeapp.presentation.practice.gameplay.WordPracticeGameplayStatusTone
import com.example.wordpracticeapp.presentation.practice.gameplay.WordPracticeQuestionIndexBadge
import com.example.wordpracticeapp.presentation.practice.gameplay.answersMatch
import com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel.PracticeMultipleChoiceQuestion
import com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel.PracticeMultipleChoiceReadyContent
import com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel.isLastPage
import com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel.pageQuestions
import com.example.wordpracticeapp.presentation.practicemultiplechoice.viewmodel.progressCurrent
import com.example.wordpracticeapp.presentation.root.screenHeaderTop
import com.example.wordpracticeapp.domain.practice.PRACTICE_MC_PAGE_SIZE
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeShadows.wordCard
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography
import com.example.wordpracticeapp.domain.practice.PracticeChallengeMode

@Composable
fun PracticeMultipleChoiceContent(
    content: PracticeMultipleChoiceReadyContent,
    onBackClick: () -> Unit,
    onOptionSelected: (wordId: String, option: String) -> Unit,
    onApplyClick: () -> Unit,
    onNextPageClick: () -> Unit,
    onFinishClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val pageQuestions = content.pageQuestions()
    val total = content.questions.size
    val progressCurrent = content.progressCurrent()
    val lastPage = content.isLastPage()
    val buttonLabel = when {
        !content.pageApplied -> strings.practiceGameplayCheckLabel
        lastPage -> strings.practiceGameplayFinishPracticeLabel
        else -> strings.practiceGameplayNextPageLabel
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(colors.bg)
            .verticalScroll(rememberScrollState()),
    ) {
        WordPracticeGameplayHeader(
            title = strings.practiceChallengeModeLabel(PracticeChallengeMode.MultipleChoice),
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
            pageQuestions.forEachIndexed { offset, question ->
                val displayIndex = content.pageIndex * PRACTICE_MC_PAGE_SIZE + offset + 1
                PracticeMultipleChoiceQuestionCard(
                    displayIndex = displayIndex,
                    question = question,
                    pageApplied = content.pageApplied,
                    onOptionSelected = { option -> onOptionSelected(question.wordId, option) },
                )
            }
        }
        WordPracticeGameplayFooter(
            buttonLabel = buttonLabel,
            showArrow = content.pageApplied && !lastPage,
            onClick = {
                when {
                    !content.pageApplied -> onApplyClick()
                    lastPage -> onFinishClick()
                    else -> onNextPageClick()
                }
            },
        )
    }
}

@Composable
private fun PracticeMultipleChoiceQuestionCard(
    displayIndex: Int,
    question: PracticeMultipleChoiceQuestion,
    pageApplied: Boolean,
    onOptionSelected: (String) -> Unit,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.wordCard)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wordCard()
            .background(colors.surface, shape)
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
                text = question.promptText,
                style = WordPracticeTypography.homeSectionTitle,
                modifier = Modifier.weight(1f),
            )
            when (question.outcome) {
                PracticeAnswerOutcome.Wrong -> WordPracticeGameplayStatusBadge(
                    label = strings.practiceGameplayWrongLabel,
                    tone = WordPracticeGameplayStatusTone.Wrong,
                )
                PracticeAnswerOutcome.Correct -> WordPracticeGameplayStatusBadge(
                    label = strings.practiceGameplayCorrectLabel,
                    tone = WordPracticeGameplayStatusTone.Correct,
                )
                PracticeAnswerOutcome.NotAnswered -> WordPracticeGameplayStatusBadge(
                    label = strings.practiceGameplayUnansweredLabel,
                    tone = WordPracticeGameplayStatusTone.Unanswered,
                )
                null -> Unit
            }
        }
        question.options.forEach { option ->
            val selected = question.selectedOption?.let { answersMatch(it, option) } == true
            val isCorrectOption = answersMatch(option, question.answerText)
            val tone = when {
                !pageApplied && selected -> WordPracticeGameplayOptionTone.Selected
                !pageApplied -> WordPracticeGameplayOptionTone.Idle
                selected && question.outcome == PracticeAnswerOutcome.Correct ->
                    WordPracticeGameplayOptionTone.Correct
                selected && question.outcome == PracticeAnswerOutcome.Wrong ->
                    WordPracticeGameplayOptionTone.Wrong
                isCorrectOption && question.outcome != PracticeAnswerOutcome.Correct ->
                    WordPracticeGameplayOptionTone.Correct
                else -> WordPracticeGameplayOptionTone.Idle
            }
            WordPracticeGameplayOptionRow(
                label = option,
                tone = tone,
                enabled = !pageApplied,
                onClick = { onOptionSelected(option) },
            )
        }
    }
}

@Preview(
    name = "Multiple choice — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
internal fun PracticeMultipleChoiceContentPreviewLight() {
    PracticePreviewTheme(dark = false) {
        PracticeMultipleChoiceContent(
            content = previewMultipleChoiceContent(applied = false),
            onBackClick = {},
            onOptionSelected = { _, _ -> },
            onApplyClick = {},
            onNextPageClick = {},
            onFinishClick = {},
        )
    }
}

@Preview(
    name = "Multiple choice results — light",
    widthDp = PRACTICE_PREVIEW_WIDTH_DP,
    heightDp = PRACTICE_PREVIEW_HEIGHT_DP,
    showBackground = true,
)
@Composable
internal fun PracticeMultipleChoiceContentResultsPreviewLight() {
    PracticePreviewTheme(dark = false) {
        PracticeMultipleChoiceContent(
            content = previewMultipleChoiceContent(applied = true),
            onBackClick = {},
            onOptionSelected = { _, _ -> },
            onApplyClick = {},
            onNextPageClick = {},
            onFinishClick = {},
        )
    }
}

private fun previewMultipleChoiceContent(applied: Boolean) = PracticeMultipleChoiceReadyContent(
    languageDirection = PracticeLanguageDirection.WordToTranslation,
    pageApplied = applied,
    questions = listOf(
        PracticeMultipleChoiceQuestion(
            wordId = "1",
            promptText = "Eloquent",
            answerText = "belagatli",
            options = listOf("titiz", "belagatli", "ufuk", "geçici"),
            selectedOption = "titiz",
            outcome = if (applied) PracticeAnswerOutcome.Wrong else null,
        ),
        PracticeMultipleChoiceQuestion(
            wordId = "2",
            promptText = "Ephemeral",
            answerText = "geçici",
            options = listOf("geçici", "fısıltı", "dirençli", "nostalji"),
            selectedOption = null,
            outcome = if (applied) PracticeAnswerOutcome.NotAnswered else null,
        ),
    ),
)
