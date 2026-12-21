package com.example.wordpracticeapp.presentation.profile

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.domain.words.WordsLoadError
import com.example.wordpracticeapp.presentation.components.foundation.WordPracticeMainTabErrorScreen
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.profileLoadErrorMessage
import com.example.wordpracticeapp.presentation.profile.composable.ProfilePreviewTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticePreview
import com.example.wordpracticeapp.presentation.theme.WordPracticeTypography

@Composable
fun ProfileError(
    error: WordsLoadError,
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    WordPracticeMainTabErrorScreen(
        title = strings.homeNavProfileLabel,
        message = strings.profileLoadErrorMessage(error),
        titleStyle = WordPracticeTypography.loginTitle,
        headerTop = WordPracticeDimens.profileHeaderTop,
        modifier = modifier,
    )
}

@Preview(
    name = "Profile error — light",
    widthDp = WordPracticePreview.PHONE_WIDTH_DP,
    heightDp = WordPracticePreview.PHONE_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_LIGHT,
)
@Composable
internal fun ProfileErrorPreviewLight() {
    ProfilePreviewTheme(dark = false) {
        ProfileError(error = WordsLoadError.Unknown())
    }
}

@Preview(
    name = "Profile error — dark",
    widthDp = WordPracticePreview.PHONE_WIDTH_DP,
    heightDp = WordPracticePreview.PHONE_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_DARK,
)
@Composable
internal fun ProfileErrorPreviewDark() {
    ProfilePreviewTheme(dark = true) {
        ProfileError(error = WordsLoadError.Unknown())
    }
}
