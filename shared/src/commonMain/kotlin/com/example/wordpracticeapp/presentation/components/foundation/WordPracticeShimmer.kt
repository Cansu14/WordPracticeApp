package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.unit.IntSize
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens
import com.example.wordpracticeapp.presentation.theme.WordPracticeTheme
import kotlin.math.max

private const val SHIMMER_DURATION_MS = 1_200
private const val SHIMMER_PREVIEW_PROGRESS = 0.35f

internal val LocalShimmerProgress = compositionLocalOf { 0f }

@Composable
fun WordPracticeShimmerHost(
    content: @Composable () -> Unit,
) {
    val transition = rememberInfiniteTransition(label = "wordPracticeShimmer")
    val animatedProgress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = SHIMMER_DURATION_MS, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "wordPracticeShimmerProgress",
    )
    val progress = if (LocalInspectionMode.current) SHIMMER_PREVIEW_PROGRESS else animatedProgress
    CompositionLocalProvider(LocalShimmerProgress provides progress) {
        content()
    }
}

@Composable
fun WordPracticeShimmerBone(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(WordPracticeDimens.homeLoadingBoneRadius),
    baseColor: Color = WordPracticeTheme.colors.shimmerBase,
    highlightColor: Color = WordPracticeTheme.colors.shimmerHighlight,
) {
    val progress = LocalShimmerProgress.current
    var size by remember { mutableStateOf(IntSize.Zero) }
    val width = max(size.width, 1).toFloat()
    val brush = Brush.linearGradient(
        colors = listOf(baseColor, highlightColor, baseColor),
        start = Offset(x = width * (progress * 2f - 1f), y = 0f),
        end = Offset(x = width * (progress * 2f), y = 0f),
    )
    Box(
        modifier = modifier
            .onSizeChanged { size = it }
            .clip(shape)
            .background(brush),
    )
}

@Composable
fun WordPracticeHeroShimmerBone(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(WordPracticeDimens.homeLoadingBoneRadius),
) {
    val colors = WordPracticeTheme.colors
    WordPracticeShimmerBone(
        modifier = modifier,
        shape = shape,
        baseColor = colors.shimmerOnHeroBase,
        highlightColor = colors.shimmerOnHeroHighlight,
    )
}