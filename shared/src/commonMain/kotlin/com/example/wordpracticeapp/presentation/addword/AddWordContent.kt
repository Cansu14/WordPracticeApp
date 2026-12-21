package com.example.wordpracticeapp.presentation.addword

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.addword.CreateWordError
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.addword.viewmodel.AddWordCategoryOption
import com.example.wordpracticeapp.presentation.addword.viewmodel.AddWordReadyContent
import com.example.wordpracticeapp.presentation.addword.viewmodel.TranslationPreviewState
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeAddCategoryChip
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCategoryChip
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCategoryChipLabelTone
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeFieldLabel
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBackButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBottomAction
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenBottomActionStyle
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScrollContentFade
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeTextField
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.addWordSaveErrorMessage
import com.example.wordpracticeapp.presentation.i18n.addWordTranslationFieldPlaceholder
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.root.screenHeaderTop
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AddWordContent(
    content: AddWordReadyContent,
    onBackClick: () -> Unit,
    onTermChange: (String) -> Unit,
    onNoteChange: (String) -> Unit,
    onCategoryToggle: (String) -> Unit,
    onAddCategoryClick: () -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val horizontal = WordPracticeDimens.screenHorizontal
    val headerTop = screenHeaderTop(WordPracticeDimens.addWordHeaderTop)
    val scrollTopInset =
        headerTop + WordPracticeDimens.screenBackButtonTouchSize + WordPracticeSpacing.space3
    val listFadeHeight = WordPracticeDimens.editCategoriesListFadeHeight
    val termFieldError = content.saveError.takeIf {
        it == CreateWordError.AlreadyInLibrary || it == CreateWordError.EmptyTerm
    }
    val termFieldErrorMessage = termFieldError?.let { strings.addWordSaveErrorMessage(it) }
    val otherSaveErrorMessage = content.saveError
        ?.takeUnless { it == CreateWordError.AlreadyInLibrary || it == CreateWordError.EmptyTerm }
        ?.let { strings.addWordSaveErrorMessage(it) }
    val translationPlaceholder =
        strings.addWordTranslationFieldPlaceholder(content.translationField.placeholder)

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
                        text = strings.addWordScreenTitle,
                        style = WordPracticeTypography.loginTitle,
                    )
                    WordPracticeTextField(
                        value = content.term,
                        onValueChange = onTermChange,
                        label = strings.addWordTermLabel,
                        placeholder = strings.addWordTermPlaceholder,
                        enabled = !content.saving,
                        isError = termFieldError != null,
                        errorMessage = termFieldErrorMessage,
                        modifier = Modifier.padding(top = WordPracticeDimens.addWordFieldGap),
                    )
                    WordPracticeTextField(
                        value = content.translationField.value,
                        onValueChange = {},
                        label = strings.addWordTranslationLabel,
                        placeholder = translationPlaceholder,
                        enabled = false,
                        modifier = Modifier.padding(top = WordPracticeDimens.addWordFieldGap),
                    )
                    WordPracticeFieldLabel(
                        text = strings.editWordAddNotesSection,
                        modifier = Modifier.padding(top = WordPracticeDimens.addWordCategorySectionTop),
                    )
                    WordPracticeTextField(
                        value = content.note,
                        onValueChange = onNoteChange,
                        placeholder = strings.setNotePlaceholder,
                        enabled = !content.saving,
                        modifier = Modifier.padding(top = WordPracticeDimens.labelFieldGap),
                    )
                    WordPracticeFieldLabel(
                        text = strings.addWordCategoryLabel,
                        modifier = Modifier.padding(top = WordPracticeDimens.addWordCategorySectionTop),
                    )
                    FlowRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = WordPracticeDimens.labelFieldGap),
                        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
                        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
                    ) {
                        content.categories.forEach { category ->
                            WordPracticeCategoryChip(
                                label = category.name,
                                selected = category.id == content.selectedCategoryId,
                                onClick = { onCategoryToggle(category.id) },
                                unselectedLabelTone = WordPracticeCategoryChipLabelTone.Prominent,
                            )
                        }
                        WordPracticeAddCategoryChip(
                            label = strings.addWordAddCategoryLabel,
                            onClick = onAddCategoryClick,
                        )
                    }
                    if (otherSaveErrorMessage != null) {
                        Text(
                            text = otherSaveErrorMessage,
                            modifier = Modifier.padding(top = WordPracticeSpacing.space4),
                            style = WordPracticeTypography.fieldLabel,
                            color = colors.favorite,
                        )
                    }
                    Spacer(
                        Modifier.height(listFadeHeight + WordPracticeSpacing.space3),
                    )
                }
                WordPracticeScrollContentFade(
                    fadeColor = colors.bg,
                    height = listFadeHeight,
                    modifier = Modifier.align(Alignment.BottomCenter),
                )
            }
            WordPracticeScreenBottomAction(
                text = strings.addWordSaveLabel,
                onClick = onSaveClick,
                enabled = content.saveEnabled,
                loading = content.saving,
                style = WordPracticeScreenBottomActionStyle.Primary,
            )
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

@Preview
@Composable
private fun AddWordContentPreview() {
    WordPracticeTheme {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            AddWordContent(
                content = AddWordReadyContent(
                    term = "Wanderlust",
                    note = "heard in a podcast",
                    categories = listOf(
                        AddWordCategoryOption("1", "Time"),
                        AddWordCategoryOption("2", "Nature"),
                        AddWordCategoryOption("3", "Communication"),
                        AddWordCategoryOption("4", "Emotions"),
                        AddWordCategoryOption("5", "Travel"),
                        AddWordCategoryOption("6", "Food"),
                        AddWordCategoryOption("7", "Work"),
                        AddWordCategoryOption("8", "Personality"),
                    ),
                    translationPreview = TranslationPreviewState.Resolved(
                        forTerm = "Wanderlust",
                        translation = "gezme tutkusu",
                        poolWordId = "id",
                    ),
                ),
                onBackClick = {},
                onTermChange = {},
                onNoteChange = {},
                onCategoryToggle = {},
                onAddCategoryClick = {},
                onSaveClick = {},
            )
        }
    }
}


@Preview(
    name = "Add word loading — light",
    widthDp = 390,
    heightDp = 844,
    showBackground = true,
)
@Composable
private fun AddWordLoadingPreviewLight() {
    WordPracticeTheme {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            AddWordLoading(onBackClick = {})
        }
    }
}
