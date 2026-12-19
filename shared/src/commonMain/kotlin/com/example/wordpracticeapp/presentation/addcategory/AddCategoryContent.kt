package com.example.wordpracticeapp.presentation.addcategory

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.domain.editcategories.CreateCategoryError
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeSheetLoadErrorCard
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeTextField
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeTextLink
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.newCategorySaveErrorMessage
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeOpacities
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
internal fun AddCategoryContent(
    nameInput: String,
    saving: Boolean,
    saveError: CreateCategoryError?,
    onNameChange: (String) -> Unit,
    onSaveClick: () -> Unit,
    onCancelClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val fieldError = saveError == CreateCategoryError.EmptyName ||
        saveError == CreateCategoryError.DuplicateName
    val sheetFailure = saveError == CreateCategoryError.Network ||
        saveError is CreateCategoryError.Unknown

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(colors.surface)
            .navigationBarsPadding()
            .padding(
                start = WordPracticeDimens.screenHorizontal,
                end = WordPracticeDimens.screenHorizontal,
                top = 10.dp,
                bottom = WordPracticeSpacing.space2,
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
            enabled = !saving,
            loading = saving,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = WordPracticeSpacing.space4)
                .padding(bottom = WordPracticeSpacing.space2),
        )
        WordPracticeTextLink(
            text = strings.setCategoryCancelLabel,
            onClick = onCancelClick,
            enabled = !saving,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = WordPracticeSpacing.space3),
        )
    }
}

@Preview(showBackground = true, widthDp = 390, name = "Add category — light")
@Composable
internal fun AddCategoryContentPreviewLight() {
    WordPracticeTheme {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            AddCategoryContent(
                nameInput = "Travel",
                saving = false,
                saveError = null,
                onNameChange = {},
                onSaveClick = {},
                onCancelClick = {},
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 390, name = "Add category — save error")
@Composable
internal fun AddCategoryContentPreviewSaveError() {
    WordPracticeTheme {
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            AddCategoryContent(
                nameInput = "Travel",
                saving = false,
                saveError = CreateCategoryError.Network,
                onNameChange = {},
                onSaveClick = {},
                onCancelClick = {},
            )
        }
    }
}