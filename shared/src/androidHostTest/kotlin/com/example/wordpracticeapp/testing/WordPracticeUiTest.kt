package com.example.wordpracticeapp.testing

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.v2.createComposeRule
import com.example.wordpracticeapp.domain.appearance.AppearanceMode
import com.example.wordpracticeapp.domain.language.UiLanguage
import com.example.wordpracticeapp.presentation.i18n.LocalUiLanguage
import com.example.wordpracticeapp.presentation.i18n.LocalUiStrings
import com.example.wordpracticeapp.presentation.i18n.uiStrings
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import com.github.takahirom.roborazzi.RobolectricDeviceQualifiers
import org.junit.Rule
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * Base for Compose UI tests on the JVM (Robolectric, native graphics, Pixel 7 screen).
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = RobolectricDeviceQualifiers.Pixel7)
abstract class WordPracticeUiTest {

    @get:Rule(order = 1)
    val composeRule = createComposeRule()

    protected fun setWordPracticeContent(
        language: UiLanguage = UiLanguage.English,
        appearance: AppearanceMode = AppearanceMode.Light,
        content: @Composable () -> Unit,
    ) {
        composeRule.setContent {
            WordPracticeTheme(appearance = appearance) {
                CompositionLocalProvider(
                    LocalUiLanguage provides language,
                    LocalUiStrings provides uiStrings(language),
                ) {
                    content()
                }
            }
        }
    }

    protected fun waitUntilExists(matcher: SemanticsMatcher, timeoutMillis: Long = WAIT_TIMEOUT_MILLIS) {
        composeRule.waitUntil(timeoutMillis) {
            composeRule.onAllNodes(matcher).fetchSemanticsNodes().isNotEmpty()
        }
        composeRule.waitForIdle()
    }

    protected fun waitUntilTextExists(text: String, timeoutMillis: Long = WAIT_TIMEOUT_MILLIS) =
        waitUntilExists(hasText(text), timeoutMillis)

    protected fun button(label: String): SemanticsMatcher = hasText(label) and hasClickAction()

    protected fun staticText(text: String): SemanticsMatcher = hasText(text) and !hasClickAction()

    private companion object {
        const val WAIT_TIMEOUT_MILLIS = 5_000L
    }
}
