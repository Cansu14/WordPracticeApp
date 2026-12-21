package com.example.wordpracticeapp.presentation.editword

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.domain.setnote.SetNoteError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeAnimatedBottomSheet
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButtonLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCategoryChip
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCenteredShimmerLineLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeLabeledFieldLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScreenTitleLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeScrollContentFade
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSheetDragHandle
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSheetLoadErrorCard
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSheetMotion
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerBone
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerLineLoading
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeTextField
import com.example.wordpracticeapp.presentation.editword.viewmodel.EditWordCategoriesState
import com.example.wordpracticeapp.presentation.editword.viewmodel.EditWordCategoryChip
import com.example.wordpracticeapp.presentation.editword.viewmodel.EditWordEffect
import com.example.wordpracticeapp.presentation.editword.viewmodel.EditWordIntent
import com.example.wordpracticeapp.presentation.editword.viewmodel.EditWordLaunch
import com.example.wordpracticeapp.presentation.editword.viewmodel.EditWordSaveError
import com.example.wordpracticeapp.presentation.editword.viewmodel.EditWordViewModel
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.editWordLoadErrorMessage
import com.example.wordpracticeapp.presentation.i18n.editWordSaveErrorMessage
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun EditWordSheet(
    launch: EditWordLaunch,
    onDismiss: () -> Unit,
    onSaved: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditWordViewModel = koinViewModel(key = "edit-${launch.wordId}") {
        parametersOf(launch)
    },
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val sheetStatus = state.status
    var visible by remember { mutableStateOf(false) }
    var pendingDismiss by remember { mutableStateOf<(() -> Unit)?>(null) }

    LaunchedEffect(Unit) {
        visible = true
    }

    LaunchedEffect(pendingDismiss, visible) {
        val action = pendingDismiss ?: return@LaunchedEffect
        if (!visible) {
            delay(WordPracticeSheetMotion.EXIT_HOLD_MS)
            action()
            pendingDismiss = null
        }
    }

    fun requestDismiss(after: () -> Unit = onDismiss) {
        pendingDismiss = after
        visible = false
    }

    LaunchedEffect(launch.wordId, launch.categoryId, launch.categoryName, launch.note) {
        viewModel.sendIntent(
            EditWordIntent.Opened(
                categoryId = launch.categoryId,
                categoryName = launch.categoryName,
                note = launch.note,
            ),
        )
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                EditWordEffect.Dismiss -> requestDismiss()
                is EditWordEffect.Saved -> requestDismiss {
                    onSaved()
                    onDismiss()
                }
            }
        }
    }

    WordPracticeAnimatedBottomSheet(
        visible = visible,
        onScrimClick = { viewModel.sendIntent(EditWordIntent.CancelClicked) },
        scrimEnabled = !sheetStatus.saving,
        modifier = modifier,
    ) {
        EditWordContent(
            categoriesState = sheetStatus.categoriesState,
            selectedCategoryId = sheetStatus.selectedCategoryId,
            noteInput = sheetStatus.noteInput,
            saving = sheetStatus.saving,
            saveError = sheetStatus.saveError,
            onCategoryToggle = { viewModel.sendIntent(EditWordIntent.CategoryToggled(it)) },
            onNoteChange = { viewModel.sendIntent(EditWordIntent.NoteChanged(it)) },
            onSaveClick = { viewModel.sendIntent(EditWordIntent.SaveClicked) },
            onCancelClick = { viewModel.sendIntent(EditWordIntent.CancelClicked) },
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun EditWordContent(
    categoriesState: EditWordCategoriesState,
    selectedCategoryId: String?,
    noteInput: String,
    saving: Boolean,
    saveError: EditWordSaveError?,
    onCategoryToggle: (String) -> Unit,
    onNoteChange: (String) -> Unit,
    onSaveClick: () -> Unit,
    onCancelClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val noteFieldError =
        (saveError as? EditWordSaveError.Note)?.error == SetNoteError.TooLong
    val sheetFailure = saveError != null && !noteFieldError

    Column(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(max = WordPracticeDimens.editWordSheetMaxHeight)
            .background(colors.surface)
            .padding(
                start = WordPracticeDimens.screenHorizontal,
                end = WordPracticeDimens.screenHorizontal,
                top = 10.dp,
                bottom = WordPracticeDimens.editWordSheetBottomPadding,
            ),
    ) {
        WordPracticeSheetDragHandle(
            modifier = Modifier.align(Alignment.CenterHorizontally),
        )
        if (categoriesState is EditWordCategoriesState.Loading) {
            WordPracticeShimmerHost {
                Column(modifier = Modifier.fillMaxWidth()) {
                    WordPracticeScreenTitleLoading(
                        width = WordPracticeDimens.editWordLoadingTitleWidth,
                        modifier = Modifier.padding(top = WordPracticeSpacing.space2),
                    )
                    WordPracticeShimmerLineLoading(
                        width = WordPracticeDimens.editWordLoadingSectionLabelWidth,
                        height = WordPracticeDimens.homeLoadingBoneHeightSm,
                        modifier = Modifier.padding(top = WordPracticeSpacing.space4),
                    )
                    WordPracticeLabeledFieldLoading(
                        modifier = Modifier.padding(top = WordPracticeSpacing.space2),
                    )
                    Spacer(Modifier.height(WordPracticeDimens.editWordNotesBottomGap))
                    WordPracticeShimmerLineLoading(
                        width = WordPracticeDimens.editWordLoadingSectionLabelWidth,
                        height = WordPracticeDimens.homeLoadingBoneHeightSm,
                    )
                    FlowRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = WordPracticeSpacing.space2),
                        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
                    ) {
                        WordPracticeShimmerBone(
                            modifier = Modifier
                                .width(WordPracticeDimens.setCategoryLoadingChipWidthShort)
                                .height(WordPracticeDimens.chipHeight),
                            shape = RoundedCornerShape(WordPracticeRadii.chip),
                        )
                        WordPracticeShimmerBone(
                            modifier = Modifier
                                .width(WordPracticeDimens.setCategoryLoadingChipWidthMedium)
                                .height(WordPracticeDimens.chipHeight),
                            shape = RoundedCornerShape(WordPracticeRadii.chip),
                        )
                        WordPracticeShimmerBone(
                            modifier = Modifier
                                .width(WordPracticeDimens.setCategoryLoadingChipWidthLong)
                                .height(WordPracticeDimens.chipHeight),
                            shape = RoundedCornerShape(WordPracticeRadii.chip),
                        )
                    }
                    WordPracticeButterButtonLoading(
                        modifier = Modifier.padding(top = WordPracticeDimens.editWordSaveTopGap),
                    )
                    WordPracticeCenteredShimmerLineLoading(
                        width = WordPracticeDimens.setCategoryLoadingCancelLabelWidth,
                        height = WordPracticeDimens.homeLoadingBoneHeightMd,
                        modifier = Modifier
                            .height(WordPracticeDimens.editWordCancelHeight)
                            .align(Alignment.CenterHorizontally),
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f, fill = false),
            ) {
                Text(
                    text = strings.editWordTitle,
                    modifier = Modifier.padding(top = WordPracticeSpacing.space2),
                    style = WordPracticeTypography.setCategorySheetTitle,
                )
                Text(
                    text = strings.editWordAddNotesSection,
                    modifier = Modifier.padding(top = WordPracticeSpacing.space4),
                    style = WordPracticeTypography.profilePreferenceLabel,
                )
                when {
                    sheetFailure && saveError != null -> {
                        WordPracticeSheetLoadErrorCard(
                            message = strings.editWordSaveErrorMessage(saveError),
                            modifier = Modifier
                                .padding(top = WordPracticeSpacing.space3)
                                .padding(bottom = WordPracticeDimens.editWordNotesBottomGap),
                        )
                    }
                    else -> {
                        WordPracticeTextField(
                            value = noteInput,
                            onValueChange = onNoteChange,
                            placeholder = strings.setNotePlaceholder,
                            enabled = !saving,
                            isError = noteFieldError,
                            modifier = Modifier.padding(top = WordPracticeSpacing.space2),
                        )
                        if (noteFieldError) {
                            Text(
                                text = strings.setNoteErrorTooLong,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = WordPracticeSpacing.space2),
                                style = WordPracticeTypography.fieldLabel,
                                color = colors.favorite,
                                textAlign = TextAlign.Center,
                            )
                        }
                        Spacer(Modifier.height(WordPracticeDimens.editWordNotesBottomGap))
                    }
                }
                Text(
                    text = strings.editWordSetCategorySection,
                    style = WordPracticeTypography.profilePreferenceLabel,
                )
                EditWordCategoriesSection(
                    categoriesState = categoriesState,
                    selectedCategoryId = selectedCategoryId,
                    onCategoryToggle = onCategoryToggle,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = WordPracticeSpacing.space2),
                )
            }
            WordPracticeButterButton(
                text = strings.editWordSaveLabel,
                onClick = onSaveClick,
                enabled = categoriesState is EditWordCategoriesState.Ready && !saving,
                loading = saving,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = WordPracticeDimens.editWordSaveTopGap),
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(WordPracticeDimens.editWordCancelHeight)
                    .clickable(
                        enabled = !saving,
                        role = Role.Button,
                        onClick = onCancelClick,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = strings.editWordCancelLabel,
                    style = WordPracticeTypography.setCategoryCancelLabel,
                    color = colors.text2,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun EditWordCategoriesSection(
    categoriesState: EditWordCategoriesState,
    selectedCategoryId: String?,
    onCategoryToggle: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    when (categoriesState) {
        EditWordCategoriesState.Loading -> Unit

        is EditWordCategoriesState.Error -> {
            WordPracticeSheetLoadErrorCard(
                message = strings.editWordLoadErrorMessage(categoriesState.error),
                modifier = modifier,
            )
        }

        is EditWordCategoriesState.Ready -> {
            val chipsScroll = rememberScrollState()
            Box(
                modifier = modifier
                    .fillMaxWidth()
                    .heightIn(max = WordPracticeDimens.setCategoryChipsMaxHeight),
            ) {
                FlowRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = WordPracticeDimens.setCategoryChipsMaxHeight)
                        .verticalScroll(chipsScroll)
                        .padding(bottom = WordPracticeDimens.setCategoryChipsFadeHeight),
                    horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
                    verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
                ) {
                    categoriesState.categories.forEach { category ->
                        EditWordCategoryChipItem(
                            category = category,
                            selected = category.id.equals(selectedCategoryId, ignoreCase = true),
                            onClick = { onCategoryToggle(category.id) },
                        )
                    }
                }
                WordPracticeScrollContentFade(
                    fadeColor = colors.surface,
                    modifier = Modifier.align(Alignment.BottomCenter),
                )
            }
        }
    }
}

@Composable
private fun EditWordCategoryChipItem(
    category: EditWordCategoryChip,
    selected: Boolean,
    onClick: () -> Unit,
) {
    WordPracticeCategoryChip(
        label = category.name,
        selected = selected,
        onClick = onClick,
    )
}
