package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticePreview
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

private const val CONFIRM_DIALOG_PREVIEW_WIDTH_DP = 390
private const val CONFIRM_DIALOG_PREVIEW_HEIGHT_DP = 420

/** Centered confirm sheet — Add Word / form visual language (surface card, pill primary, text cancel). */
@Composable
fun WordPracticeConfirmDialog(
    title: String,
    message: String,
    confirmLabel: String,
    cancelLabel: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        WordPracticeConfirmDialogCard(
            title = title,
            message = message,
            confirmLabel = confirmLabel,
            cancelLabel = cancelLabel,
            onConfirm = onConfirm,
            onDismiss = onDismiss,
        )
    }
}

@Composable
fun WordPracticeConfirmDialogCard(
    title: String,
    message: String,
    confirmLabel: String,
    cancelLabel: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = WordPracticeDimens.screenHorizontal),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(shape)
                .background(colors.surface, shape)
                .border(
                    width = WordPracticeDimens.fieldBorderWidth,
                    color = colors.border,
                    shape = shape,
                )
                .padding(WordPracticeDimens.confirmDialogPadding),
        ) {
            Text(
                text = title,
                style = WordPracticeTypography.loginTitle,
                color = colors.text1,
            )
            Text(
                text = message,
                modifier = Modifier.padding(top = WordPracticeSpacing.space2),
                style = WordPracticeTypography.loginSubtitle,
                color = colors.text2,
            )
            WordPracticePrimaryButton(
                text = confirmLabel,
                onClick = onConfirm,
                modifier = Modifier.padding(top = WordPracticeSpacing.space4),
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = WordPracticeSpacing.space3),
                contentAlignment = Alignment.Center,
            ) {
                WordPracticeTextLink(
                    text = cancelLabel,
                    onClick = onDismiss,
                )
            }
        }
    }
}

@Preview(
    name = "Confirm dialog card — dark",
    widthDp = CONFIRM_DIALOG_PREVIEW_WIDTH_DP,
    heightDp = CONFIRM_DIALOG_PREVIEW_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_DARK,
)
@Composable
internal fun WordPracticeConfirmDialogCardDarkPreview() {
    WordPracticeConfirmDialogCardPreview(dark = true)
}

@Composable
private fun WordPracticeConfirmDialogCardPreview(dark: Boolean) {
    WordPracticeTheme(appearance = if (dark) AppearanceMode.Dark else AppearanceMode.Light) {
        val strings = uiStrings(UiLanguage.Turkish)
        val colors = WordPracticeTheme.colors
        CompositionLocalProvider(LocalUiStrings provides strings) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colors.sheetScrim),
                contentAlignment = Alignment.Center,
            ) {
                WordPracticeConfirmDialogCard(
                    title = strings.addWordMissingTranslationTitle,
                    message = strings.addWordMissingTranslationMessage,
                    confirmLabel = strings.addWordMissingTranslationConfirm,
                    cancelLabel = strings.addWordMissingTranslationDismiss,
                    onConfirm = {},
                    onDismiss = {},
                )
            }
        }
    }
}