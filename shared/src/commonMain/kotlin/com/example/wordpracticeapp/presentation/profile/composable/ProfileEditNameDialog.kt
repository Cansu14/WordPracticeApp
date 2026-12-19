package com.example.wordpracticeapp.presentation.profile.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeButterButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeTextField
import com.example.wordpracticeapp.presentation.components.foundation.wordPracticePressScale
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.profileEditNameErrorMessage
import com.example.wordpracticeapp.presentation.profile.viewmodel.ProfileEditNameError
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticePreview
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
internal fun ProfileEditNameDialog(
    draft: String,
    saving: Boolean,
    error: ProfileEditNameError?,
    onDraftChange: (String) -> Unit,
    onSave: () -> Unit,
    onDismiss: () -> Unit,
) {
    Dialog(
        onDismissRequest = { if (!saving) onDismiss() },
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        ProfileEditNameOverlay(
            draft = draft,
            saving = saving,
            error = error,
            onDraftChange = onDraftChange,
            onSave = onSave,
            onDismiss = onDismiss,
        )
    }
}

@Composable
internal fun ProfileEditNameOverlay(
    draft: String,
    saving: Boolean,
    error: ProfileEditNameError?,
    onDraftChange: (String) -> Unit,
    onSave: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(colors.sheetScrim)
            .imePadding()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                enabled = !saving,
                role = Role.Button,
                onClick = onDismiss,
            ),
        contentAlignment = Alignment.Center,
    ) {
        ProfileEditNameCard(
            draft = draft,
            saving = saving,
            error = error,
            onDraftChange = onDraftChange,
            onSave = onSave,
            onDismiss = onDismiss,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = WordPracticeDimens.practiceResultDialogHorizontalMargin)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = {},
                ),
        )
    }
}

@Composable
internal fun ProfileEditNameCard(
    draft: String,
    saving: Boolean,
    error: ProfileEditNameError?,
    onDraftChange: (String) -> Unit,
    onSave: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    Column(
        modifier = modifier
            .clip(shape)
            .background(colors.surface, shape)
            .border(
                width = WordPracticeDimens.fieldBorderWidth,
                color = colors.border,
                shape = shape,
            )
            .padding(WordPracticeSpacing.space5),
        verticalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Text(
            text = strings.profileEditNameTitle,
            style = WordPracticeTypography.homeSectionTitle,
        )
        WordPracticeTextField(
            value = draft,
            onValueChange = onDraftChange,
            label = strings.profileEditNameLabel,
            placeholder = strings.profileEditNamePlaceholder,
            enabled = !saving,
            isError = error != null,
            errorMessage = error?.let { strings.profileEditNameErrorMessage(it) },
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { if (!saving) onSave() }),
        )
        WordPracticeButterButton(
            text = strings.profileEditNameSave,
            onClick = onSave,
            enabled = !saving,
            loading = saving,
        )
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center,
        ) {
            val cancelInteraction = remember { MutableInteractionSource() }
            Text(
                text = strings.profileEditNameCancel,
                modifier = Modifier
                    .wordPracticePressScale(cancelInteraction)
                    .clickable(
                        interactionSource = cancelInteraction,
                        indication = null,
                        enabled = !saving,
                        role = Role.Button,
                        onClick = onDismiss,
                    )
                    .padding(vertical = WordPracticeSpacing.space2),
                style = WordPracticeTypography.buttonPrimary,
                color = colors.text1,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Preview(
    name = "Edit name — light",
    widthDp = WordPracticePreview.PHONE_WIDTH_DP,
    heightDp = WordPracticePreview.PHONE_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_LIGHT,
)
@Composable
internal fun ProfileEditNameOverlayLightPreview() {
    ProfileEditNameOverlayPreview(dark = false)
}

@Preview(
    name = "Edit name — dark",
    widthDp = WordPracticePreview.PHONE_WIDTH_DP,
    heightDp = WordPracticePreview.PHONE_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_DARK,
)
@Composable
internal fun ProfileEditNameOverlayDarkPreview() {
    ProfileEditNameOverlayPreview(dark = true)
}

@Composable
private fun ProfileEditNameOverlayPreview(dark: Boolean) {
    ProfilePreviewTheme(dark = dark) {
        ProfileEditNameOverlay(
            draft = "Elif Yılmaz",
            saving = false,
            error = null,
            onDraftChange = {},
            onSave = {},
            onDismiss = {},
        )
    }
}
