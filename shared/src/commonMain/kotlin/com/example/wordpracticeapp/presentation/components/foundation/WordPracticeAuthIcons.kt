package com.example.wordpracticeapp.presentation.components.foundation

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens

@Composable
fun WordPracticeEmailIcon(tint: Color, modifier: Modifier = Modifier) {
    Icon(
        imageVector = emailOutlineIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(WordPracticeDimens.loginIconSize),
    )
}

@Composable
fun WordPracticeLockIcon(tint: Color, modifier: Modifier = Modifier) {
    Icon(
        imageVector = lockOutlineIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(WordPracticeDimens.loginIconSize),
    )
}

@Composable
fun WordPracticeEyeIcon(tint: Color, modifier: Modifier = Modifier) {
    Icon(
        imageVector = eyeOutlineIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(WordPracticeDimens.loginIconSize),
    )
}

private val emailOutlineIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "EmailOutline",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        path(
            fill = SolidColor(Color.Black),
            fillAlpha = 0f,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 2f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
            pathFillType = PathFillType.NonZero,
        ) {
            moveTo(3f, 8f)
            arcTo(2f, 2f, 0f, false, true, 5f, 6f)
            horizontalLineTo(19f)
            arcTo(2f, 2f, 0f, false, true, 21f, 8f)
            verticalLineTo(16f)
            arcTo(2f, 2f, 0f, false, true, 19f, 18f)
            horizontalLineTo(5f)
            arcTo(2f, 2f, 0f, false, true, 3f, 16f)
            close()
        }
        path(
            fill = SolidColor(Color.Black),
            fillAlpha = 0f,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 2f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
        ) {
            moveTo(4f, 7f)
            lineTo(12f, 13f)
            lineTo(20f, 7f)
        }
    }.build()
}

private val lockOutlineIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "LockOutline",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        path(
            fill = SolidColor(Color.Black),
            fillAlpha = 0f,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 2f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
        ) {
            moveTo(5f, 11f)
            horizontalLineTo(19f)
            verticalLineTo(20f)
            arcTo(3f, 3f, 0f, false, true, 16f, 23f)
            horizontalLineTo(8f)
            arcTo(3f, 3f, 0f, false, true, 5f, 20f)
            close()
        }
        path(
            fill = SolidColor(Color.Black),
            fillAlpha = 0f,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 2f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
        ) {
            moveTo(8f, 11f)
            verticalLineTo(8f)
            arcTo(4f, 4f, 0f, false, true, 16f, 8f)
            verticalLineTo(11f)
        }
    }.build()
}

private val eyeOutlineIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "EyeOutline",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        path(
            fill = SolidColor(Color.Black),
            fillAlpha = 0f,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 2f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
        ) {
            moveTo(2f, 12f)
            curveTo(2f, 12f, 5.5f, 5.5f, 12f, 5.5f)
            curveTo(18.5f, 5.5f, 22f, 12f, 22f, 12f)
            curveTo(22f, 12f, 18.5f, 18.5f, 12f, 18.5f)
            curveTo(5.5f, 18.5f, 2f, 12f, 2f, 12f)
        }
        path(
            fill = SolidColor(Color.Black),
            fillAlpha = 0f,
            stroke = SolidColor(Color.Black),
            strokeLineWidth = 2f,
            strokeLineCap = StrokeCap.Round,
            strokeLineJoin = StrokeJoin.Round,
        ) {
            moveTo(12f, 15f)
            arcTo(3f, 3f, 0f, true, true, 12f, 9f)
            arcTo(3f, 3f, 0f, true, true, 12f, 15f)
        }
    }.build()
}