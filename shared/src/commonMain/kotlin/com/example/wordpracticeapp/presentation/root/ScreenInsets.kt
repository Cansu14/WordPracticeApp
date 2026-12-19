package com.example.wordpracticeapp.presentation.root

import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Status-bar inset for screen content. Destinations draw edge-to-edge so scroll can pass under it. */
val LocalScreenTopInset = compositionLocalOf { 0.dp }

@Composable
fun screenHeaderTop(headerTop: Dp): Dp = LocalScreenTopInset.current + headerTop
