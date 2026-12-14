package com.example.wordpracticeapp.presentation.profile

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordpracticeapp.presentation.profile.composable.ProfilePreviewTheme
import com.example.wordpracticeapp.presentation.profile.viewmodel.ProfileReadyContent
import com.example.wordpracticeapp.presentation.theme.WordPracticePreview

@Preview(
    name = "Profile content — light",
    widthDp = WordPracticePreview.PHONE_WIDTH_DP,
    heightDp = WordPracticePreview.PHONE_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_LIGHT,
)
@Composable
internal fun ProfileContentLightPreview() {
    profileContentPreview(dark = false)
}

@Preview(
    name = "Profile content — dark",
    widthDp = WordPracticePreview.PHONE_WIDTH_DP,
    heightDp = WordPracticePreview.PHONE_HEIGHT_DP,
    showBackground = true,
    backgroundColor = WordPracticePreview.BACKGROUND_DARK,
)
@Composable
internal fun ProfileContentDarkPreview() {
    profileContentPreview(dark = true)
}

@Composable
private fun profileContentPreview(dark: Boolean) {
    ProfilePreviewTheme(dark = dark) {
        ProfileContent(
            content = ProfileReadyContent(
                displayName = "Elif Yılmaz",
                email = "elif.yilmaz@gmail.com",
                totalWordCount = 248,
                practiceCorrectCount = 312,
                practiceWrongCount = 88,
                notificationsEnabled = true,
            ),
            onUiLanguageSelected = {},
            onNotificationsToggled = {},
            onLogOutClick = {},
            onBottomTabSelected = {},
        )
    }
}