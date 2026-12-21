package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.login.LoginPreviewTheme
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeFontFamily
import com.example.wordpracticeapp.presentation.theme.WordPracticeSpacing
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import org.jetbrains.compose.resources.painterResource
import wordpracticeapp.shared.generated.resources.Res
import wordpracticeapp.shared.generated.resources.vocabee_logo

/**
 * Vocabee brand row: logo beside wordmark.
 * Same logo in light/dark. Light: dark "Voca" + purple "bee". Dark: white "Voca" + yellow "bee".
 */
@Composable
fun WordPracticeBrandMark(
    modifier: Modifier = Modifier,
) {
    val strings = LocalUiStrings.current
    val colors = WordPracticeTheme.colors
    val vocaColor = if (colors.isDark) colors.heroText else colors.text1
    val beeColor = if (colors.isDark) colors.heroButton else colors.primary
    Row(
        modifier = modifier.semantics { contentDescription = strings.appBrandName },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(WordPracticeSpacing.space3),
    ) {
        Image(
            painter = painterResource(Res.drawable.vocabee_logo),
            contentDescription = null,
            modifier = Modifier.size(WordPracticeDimens.loginBrandLogoSize),
        )
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(color = vocaColor)) {
                    append(strings.appBrandNameLead)
                }
                withStyle(SpanStyle(color = beeColor)) {
                    append(strings.appBrandNameTail)
                }
            },
            style = TextStyle(
                fontFamily = WordPracticeFontFamily.fredoka,
                fontWeight = FontWeight.SemiBold,
                fontSize = 28.sp,
                lineHeight = 34.sp,
            ),
        )
    }
}

@Preview(name = "Brand mark — light", showBackground = true)
@Composable
private fun WordPracticeBrandMarkPreviewLight() {
    LoginPreviewTheme(dark = false) {
        WordPracticeBrandMark()
    }
}

@Preview(name = "Brand mark — dark", showBackground = true, backgroundColor = 0xFF1B1426)
@Composable
private fun WordPracticeBrandMarkPreviewDark() {
    LoginPreviewTheme(dark = true) {
        WordPracticeBrandMark()
    }
}
