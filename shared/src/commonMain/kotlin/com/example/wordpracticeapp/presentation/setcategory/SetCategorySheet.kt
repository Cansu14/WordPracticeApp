package com.example.wordpracticeapp.presentation.setcategory

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.wordpracticeapp.domain.setcategory.SetCategoryLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCategoryChip
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSheetLoadErrorCard
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerBone
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeShimmerHost
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.setCategoryLoadErrorMessage
import com.example.wordpracticeapp.presentation.i18n.setCategorySaveErrorMessage
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryCategoriesState
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryChipModel
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryEffect
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryIntent
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryLaunch
import com.example.wordpracticeapp.presentation.setcategory.viewmodel.SetCategoryViewModel
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeOpacities
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography
import kotlinx.coroutines.flow.collectLatest
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun SetCategorySheet(
    launch: SetCategoryLaunch,
    onDismiss: () -> Unit,
    onSaved: (wordId: String, categoryId: String?, categoryName: String?) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SetCategoryViewModel = koinViewModel(key = launch.wordId) { parametersOf(launch) },
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val sheetStatus = state.status

    LaunchedEffect(launch.wordId, launch.categoryId, launch.categoryName) {
        viewModel.sendIntent(
            SetCategoryIntent.Opened(
                categoryId = launch.categoryId,
                categoryName = launch.categoryName,
            ),
        )
    }

    LaunchedEffect(viewModel) {
        viewModel.effect.collectLatest { effect ->
            when (effect) {
                SetCategoryEffect.Dismiss -> onDismiss()
                is SetCategoryEffect.Saved -> {
                    onSaved(effect.wordId, effect.categoryId, effect.categoryName)
                    onDismiss()
                }
            }
        }
    }

    val colors = WordPracticeTheme.colors
    val sheetShape = RoundedCornerShape(
        topStart = WordPracticeRadii.xl,
        topEnd = WordPracticeRadii.xl,
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.sheetScrim)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                role = Role.Button,
                onClick = { viewModel.sendIntent(SetCategoryIntent.CancelClicked) },
            ),
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .clip(sheetShape)
                .background(colors.surface)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = {},
                )
                .navigationBarsPadding(),
        ) {
            SetCategorySheetLayout(
                categoriesState = sheetStatus.categoriesState,
                selectedCategoryId = sheetStatus.selectedCategoryId,
                saving = sheetStatus.saving,
                saveError = sheetStatus.saveError,
                onCategoryToggle = { viewModel.sendIntent(SetCategoryIntent.CategoryToggled(it)) },
                onSaveClick = { viewModel.sendIntent(SetCategoryIntent.SaveClicked) },
                onCancelClick = { viewModel.sendIntent(SetCategoryIntent.CancelClicked) },
            )
        }
    }
}

@Composable
internal fun SetCategorySheetLayout(
    categoriesState: SetCategoryCategoriesState,
    selectedCategoryId: String?,
    saving: Boolean,
    saveError: SetCategoryLoadError?,
    onCategoryToggle: (String) -> Unit,
    onSaveClick: () -> Unit,
    onCancelClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(WordPracticeDimens.setCategorySheetHeight)
            .background(colors.surface)
            .padding(
                start = WordPracticeDimens.screenHorizontal,
                end = WordPracticeDimens.screenHorizontal,
                top = 10.dp,
                bottom = WordPracticeSpacing.space4,
            ),
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .width(40.dp)
                .height(4.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(colors.text2.copy(alpha = WordPracticeOpacities.sheetDragHandle)),
        )
        Text(
            text = strings.setCategoryTitle,
            modifier = Modifier.padding(top = WordPracticeSpacing.space2),
            style = WordPracticeTypography.setCategorySheetTitle,
        )
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
        ) {
            SetCategoryChipsSection(
                categoriesState = categoriesState,
                selectedCategoryId = selectedCategoryId,
                onCategoryToggle = onCategoryToggle,
                modifier = Modifier.fillMaxSize(),
            )
            if (categoriesState is SetCategoryCategoriesState.Ready) {
                SetCategoryChipsScrollFade(
                    modifier = Modifier.align(Alignment.BottomCenter),
                )
            }
        }
        SetCategorySheetActions(
            saveEnabled = categoriesState is SetCategoryCategoriesState.Ready,
            saveLoading = saving,
            saveError = saveError,
            onSaveClick = onSaveClick,
            onCancelClick = onCancelClick,
        )
    }
}

@Composable
private fun SetCategoryChipsScrollFade(modifier: Modifier = Modifier) {
    val colors = WordPracticeTheme.colors
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(WordPracticeDimens.setCategoryChipsFadeHeight)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        colors.surface.copy(alpha = 0f),
                        colors.surface,
                    ),
                ),
            ),
    )
}

@Composable
private fun SetCategorySheetActions(
    saveEnabled: Boolean,
    saveLoading: Boolean,
    saveError: SetCategoryLoadError?,
    onSaveClick: () -> Unit,
    onCancelClick: () -> Unit,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    Column(modifier = Modifier.fillMaxWidth()) {
        if (saveError != null) {
            WordPracticeSheetLoadErrorCard(
                message = strings.setCategorySaveErrorMessage(saveError),
                modifier = Modifier.padding(top = WordPracticeSpacing.space2),
            )
        }
        WordPracticeButterButton(
            text = strings.setCategorySaveLabel,
            onClick = onSaveClick,
            enabled = saveEnabled && saveError == null,
            loading = saveLoading,
            modifier = Modifier.padding(top = WordPracticeSpacing.space2),
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(WordPracticeDimens.touchMin)
                .clickable(role = Role.Button, onClick = onCancelClick),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = strings.setCategoryCancelLabel,
                style = WordPracticeTypography.setCategoryCancelLabel,
                color = colors.text2,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SetCategoryChipsSection(
    categoriesState: SetCategoryCategoriesState,
    selectedCategoryId: String?,
    onCategoryToggle: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val chipsScroll = rememberScrollState()
    Box(modifier = modifier.fillMaxSize()) {
        when (categoriesState) {
            SetCategoryCategoriesState.Loading -> {
                SetCategoryChipsLoading(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = WordPracticeSpacing.space3),
                )
            }

            is SetCategoryCategoriesState.Error -> {
                val strings = LocalUiStrings.current
                WordPracticeSheetLoadErrorCard(
                    message = strings.setCategoryLoadErrorMessage(categoriesState.error),
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = WordPracticeSpacing.space3),
                )
            }

            is SetCategoryCategoriesState.Ready -> {
                FlowRow(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = WordPracticeSpacing.space3)
                        .verticalScroll(chipsScroll)
                        .padding(bottom = WordPracticeDimens.setCategoryChipsFadeHeight),
                    horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
                    verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
                ) {
                    categoriesState.categories.forEach { category ->
                        WordPracticeCategoryChip(
                            label = category.name,
                            selected = category.id.equals(selectedCategoryId, ignoreCase = true),
                            onClick = { onCategoryToggle(category.id) },
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SetCategoryChipsLoading(modifier: Modifier = Modifier) {
    WordPracticeShimmerHost {
        FlowRow(
            modifier = modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
            verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space2),
        ) {
            SetCategoryLoadingChip(WordPracticeDimens.setCategoryLoadingChipWidthMedium)
            SetCategoryLoadingChip(WordPracticeDimens.setCategoryLoadingChipWidthLong)
            SetCategoryLoadingChip(WordPracticeDimens.setCategoryLoadingChipWidthShort)
            SetCategoryLoadingChip(WordPracticeDimens.setCategoryLoadingChipWidthLong)
            SetCategoryLoadingChip(WordPracticeDimens.setCategoryLoadingChipWidthMedium)
        }
    }
}

@Composable
private fun SetCategoryLoadingChip(width: Dp) {
    WordPracticeShimmerBone(
        modifier = Modifier
            .width(width)
            .height(WordPracticeDimens.chipHeight),
        shape = RoundedCornerShape(WordPracticeRadii.chip),
    )
}