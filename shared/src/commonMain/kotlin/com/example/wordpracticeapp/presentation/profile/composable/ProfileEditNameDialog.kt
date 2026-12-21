package com.example.wordpracticeapp.presentation.profile.composable

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeTextFieldDialog
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeTextFieldDialogOverlay
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.profileEditNameErrorMessage
import com.example.wordpracticeapp.presentation.profile.viewmodel.ProfileEditNameError
import com.example.wordpracticeapp.presentation.theme.WordPracticePreview

@Composable
internal fun ProfileEditNameDialog(
    draft: String,
    saving: Boolean,
    error: ProfileEditNameError?,
    onDraftChange: (String) -> Unit,
    onSave: () -> Unit,
    onDismiss: () -> Unit,
) {
    val strings = LocalUiStrings.current
    WordPracticeTextFieldDialog(
        title = strings.profileEditNameTitle,
        draft = draft,
        label = strings.profileEditNameLabel,
        placeholder = strings.profileEditNamePlaceholder,
        saveLabel = strings.profileEditNameSave,
        cancelLabel = strings.profileEditNameCancel,
        saving = saving,
        errorMessage = error?.let { strings.profileEditNameErrorMessage(it) },
        onDraftChange = onDraftChange,
        onSave = onSave,
        onDismiss = onDismiss,
    )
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
    val strings = LocalUiStrings.current
    ProfilePreviewTheme(dark = dark) {
        WordPracticeTextFieldDialogOverlay(
            title = strings.profileEditNameTitle,
            draft = "Elif Yılmaz",
            label = strings.profileEditNameLabel,
            placeholder = strings.profileEditNamePlaceholder,
            saveLabel = strings.profileEditNameSave,
            cancelLabel = strings.profileEditNameCancel,
            saving = false,
            errorMessage = null,
            onDraftChange = {},
            onSave = {},
            onDismiss = {},
        )
    }
}
