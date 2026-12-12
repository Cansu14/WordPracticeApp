package com.example.wordpracticeapp.presentation.editcategories

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSheetLoadErrorCard
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeTextField
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeTextLink
import com.example.wordpracticeapp.presentation.addcategory.AddCategorySheetState
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.newCategorySaveErrorMessage
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeOpacities
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import kotlinx.coroutines.delay

private const val ADD_CATEGORY_SCRIM_ENTER_MS = 320
private const val ADD_CATEGORY_SCRIM_EXIT_MS = 240
private const val ADD_CATEGORY_SHEET_ENTER_MS = 420
private const val ADD_CATEGORY_SHEET_EXIT_MS = 320
internal const val ADD_CATEGORY_SHEET_EXIT_HOLD_MS = 360L

@Composable
fun AnimatedAddCategorySheetHost(
    sheet: AddCategorySheetState,
    onNameChange: (String) -> Unit,
    onSaveClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var cachedSheet by remember { mutableStateOf<AddCategorySheetState.Visible?>(null) }
    val open = sheet is AddCategorySheetState.Visible
    if (sheet is AddCategorySheetState.Visible) {
        cachedSheet = sheet
    }
    val activeSheet = cachedSheet ?: return

    AddCategorySheetOverlay(
        visible = open,
        sheet = activeSheet,
        onNameChange = onNameChange,
        onSaveClick = onSaveClick,
        onDismiss = onDismiss,
        modifier = modifier,
    )

    LaunchedEffect(open) {
        if (!open) {
            delay(ADD_CATEGORY_SHEET_EXIT_HOLD_MS)
            cachedSheet = null
        }
    }
}

@Composable
fun AddCategorySheetOverlay(
    visible: Boolean,
    sheet: AddCategorySheetState.Visible,
    onNameChange: (String) -> Unit,
    onSaveClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val sheetShape = RoundedCornerShape(
        topStart = WordPracticeRadii.xl,
        topEnd = WordPracticeRadii.xl,
    )

    Box(modifier = modifier.fillMaxSize()) {
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(tween(durationMillis = ADD_CATEGORY_SCRIM_ENTER_MS)),
            exit = fadeOut(tween(durationMillis = ADD_CATEGORY_SCRIM_EXIT_MS)),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colors.sheetScrim)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        enabled = !sheet.saving,
                        role = Role.Button,
                        onClick = onDismiss,
                    ),
            )
        }
        AnimatedVisibility(
            visible = visible,
            enter = slideInVertically(
                initialOffsetY = { fullHeight -> fullHeight },
                animationSpec = tween(
                    durationMillis = ADD_CATEGORY_SHEET_ENTER_MS,
                    easing = FastOutSlowInEasing,
                ),
            ),
            exit = slideOutVertically(
                targetOffsetY = { fullHeight -> fullHeight },
                animationSpec = tween(
                    durationMillis = ADD_CATEGORY_SHEET_EXIT_MS,
                    easing = FastOutSlowInEasing,
                ),
            ),
            modifier = Modifier.align(Alignment.BottomCenter),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding()
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {},
                    ),
            ) {
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .clip(sheetShape)
                        .background(colors.surface),
                )
                AddCategorySheetLayout(
                    nameInput = sheet.nameInput,
                    saving = sheet.saving,
                    saveError = sheet.saveError,
                    onNameChange = onNameChange,
                    onSaveClick = onSaveClick,
                    onDismiss = onDismiss,
                )
            }
        }
    }
}

@Composable
internal fun AddCategorySheetLayout(
    nameInput: String,
    saving: Boolean,
    saveError: CreateCategoryError?,
    onNameChange: (String) -> Unit,
    onSaveClick: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val fieldError = saveError == CreateCategoryError.EmptyName ||
        saveError == CreateCategoryError.DuplicateName
    val sheetFailure = saveError == CreateCategoryError.Network ||
        saveError is CreateCategoryError.Unknown
    val primaryEnabled = !saving && !sheetFailure

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(
                start = WordPracticeDimens.screenHorizontal,
                end = WordPracticeDimens.screenHorizontal,
                top = 10.dp,
                bottom = WordPracticeDimens.editCategoriesFooterBottom,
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
            text = strings.newCategorySheetTitle,
            modifier = Modifier.padding(top = WordPracticeSpacing.space2),
            style = WordPracticeTypography.setCategorySheetTitle,
        )
        if (sheetFailure && saveError != null) {
            WordPracticeSheetLoadErrorCard(
                message = strings.newCategorySaveErrorMessage(saveError),
                modifier = Modifier.padding(top = WordPracticeSpacing.space4),
            )
        } else {
            WordPracticeTextField(
                value = nameInput,
                onValueChange = onNameChange,
                placeholder = strings.newCategoryNamePlaceholder,
                enabled = !saving,
                isError = fieldError,
                modifier = Modifier.padding(top = WordPracticeSpacing.space4),
            )
            if (saveError != null && fieldError) {
                Text(
                    text = strings.newCategorySaveErrorMessage(saveError),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = WordPracticeSpacing.space2),
                    style = WordPracticeTypography.fieldLabel,
                    color = colors.favorite,
                    textAlign = TextAlign.Center,
                )
            }
        }
        WordPracticeButterButton(
            text = strings.editCategoriesAddLabel,
            onClick = onSaveClick,
            enabled = primaryEnabled,
            loading = saving,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = WordPracticeSpacing.space4)
                .padding(bottom = WordPracticeSpacing.space2),
        )
        WordPracticeTextLink(
            text = strings.setCategoryCancelLabel,
            onClick = onDismiss,
            enabled = !saving,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = WordPracticeSpacing.space3),
        )
    }
}

@Preview(showBackground = true, widthDp = 390)
@Composable
private fun AddCategorySheetLayoutPreview() {
    WordPracticeTheme {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            AddCategorySheetLayout(
                nameInput = "Travel",
                saving = false,
                saveError = null,
                onNameChange = {},
                onSaveClick = {},
                onDismiss = {},
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, name = "Add category — save error")
@Composable
private fun AddCategorySheetLayoutErrorPreview() {
    WordPracticeTheme {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            AddCategorySheetLayout(
                nameInput = "Travel",
                saving = false,
                saveError = CreateCategoryError.Network,
                onNameChange = {},
                onSaveClick = {},
                onDismiss = {},
            )
        }
    }
}