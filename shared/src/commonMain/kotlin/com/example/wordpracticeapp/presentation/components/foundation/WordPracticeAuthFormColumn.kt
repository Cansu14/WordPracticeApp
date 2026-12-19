package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.wordpracticeapp.presentation.root.LocalScreenTopInset
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens

/**
 * Vertically centered auth form body (slightly above true center).
 * Footer prompt stays outside this column.
 */
@Composable
fun WordPracticeAuthFormColumn(
    scrollable: Boolean = false,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    val scroll = rememberScrollState()
    Column(
        modifier = modifier
            .fillMaxWidth()
            .then(if (scrollable) Modifier.fillMaxSize().verticalScroll(scroll) else Modifier)
            .padding(
                start = WordPracticeDimens.screenHorizontal,
                end = WordPracticeDimens.screenHorizontal,
                top = LocalScreenTopInset.current,
            )
            .offset(y = -WordPracticeDimens.loginContentCenterLift),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        content = content,
    )
}
