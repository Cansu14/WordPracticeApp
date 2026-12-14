package com.example.wordpracticeapp.presentation.profile.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeCircleIconButton
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeProfileLogOutIcon
import com.example.wordpracticeapp.presentation.components.foundation.wordPracticePressScale
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeRadii
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticePreview
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
internal fun ProfileLogOutConfirmDialog(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        ProfileLogOutConfirmCard(
            onConfirm = onConfirm,
            onDismiss = onDismiss,
        )
    }
}

@Composable
internal fun ProfileLogOutConfirmCard(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.xl)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = WordPracticeDimens.profileLogOutDialogHorizontalMargin),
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
                .padding(WordPracticeDimens.profileLogOutDialogPadding),
        ) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.TopCenter,
            ) {
                WordPracticeCircleIconButton(
                    contentDescription = strings.profileLogOutLabel,
                    onClick = {},
                    enabled = false,
                    usePressScale = false,
                    containerColor = colors.profileLogOutDialogIconBackground,
                    circleSize = WordPracticeDimens.profileLogOutDialogIconCircleSize,
                    touchSize = WordPracticeDimens.touchMin,
                ) {
                    WordPracticeProfileLogOutIcon(tint = colors.profileLogOutDialogIconTint)
                }
            }
            Text(
                text = strings.profileLogOutConfirmTitle,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = WordPracticeDimens.profileLogOutDialogIconToTitleGap),
                style = WordPracticeTypography.profilePreferencesTitle,
                textAlign = TextAlign.Center,
            )
            Text(
                text = strings.profileLogOutConfirmMessage,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = WordPracticeSpacing.space2),
                style = WordPracticeTypography.loginSubtitle,
                color = colors.text2,
                textAlign = TextAlign.Center,
            )
            ProfileLogOutDialogFavoriteButton(
                text = strings.profileLogOutLabel,
                onClick = onConfirm,
                modifier = Modifier.padding(top = WordPracticeSpacing.space4),
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = WordPracticeSpacing.space3),
                contentAlignment = Alignment.Center,
            ) {
                val cancelInteraction = remember { MutableInteractionSource() }
                Text(
                    text = strings.profileLogOutConfirmCancel,
                    modifier = Modifier
                        .wordPracticePressScale(cancelInteraction)
                        .clickable(
                            interactionSource = cancelInteraction,
                            indication = null,
                            role = Role.Button,
                            onClick = onDismiss,
                        )
                        .padding(vertical = WordPracticeSpacing.space2),
                    style = WordPracticeTypography.buttonPrimary,
                    color = colors.text1,
                )
            }
        }
    }
}

@Composable
private fun ProfileLogOutDialogFavoriteButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = WordPracticeTheme.colors
    val shape = RoundedCornerShape(WordPracticeRadii.pill)
    val interactionSource = remember { MutableInteractionSource() }
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(WordPracticeDimens.primaryButtonHeight)
            .wordPracticePressScale(interactionSource)
            .clip(shape)
            .background(colors.profileLogOutDialogButtonBackground)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = WordPracticeTypography.buttonPrimary,
            color = colors.profileLogOutDialogButtonLabel,
        )
    }
}

@Preview(
    name = "Log out confirm — dark",
    widthDp = WordPracticePreview.PHONE_WIDTH_DP,
    heightDp = WordPracticePreview.LOG_OUT_DIALOG_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_DARK,
)
@Composable
internal fun ProfileLogOutConfirmCardDarkPreview() {
    ProfileLogOutConfirmCardPreview(dark = true)
}

@Preview(
    name = "Log out confirm — light",
    widthDp = WordPracticePreview.PHONE_WIDTH_DP,
    heightDp = WordPracticePreview.LOG_OUT_DIALOG_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_LIGHT,
)
@Composable
internal fun ProfileLogOutConfirmCardLightPreview() {
    ProfileLogOutConfirmCardPreview(dark = false)
}

@Composable
private fun ProfileLogOutConfirmCardPreview(dark: Boolean) {
    ProfilePreviewTheme(dark = dark) {
        val colors = WordPracticeTheme.colors
        CompositionLocalProvider(LocalUiStrings provides uiStrings(UiLanguage.English)) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(colors.sheetScrim),
                contentAlignment = Alignment.Center,
            ) {
                ProfileLogOutConfirmCard(
                    onConfirm = {},
                    onDismiss = {},
                    modifier = Modifier.padding(horizontal = WordPracticeSpacing.space2),
                )
            }
        }
    }
}