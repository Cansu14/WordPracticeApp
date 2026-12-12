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
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.wordpracticeapp.presentation.theme.WordPracticeDimens

private const val STATUS_ICON_STROKE = 2f

private fun ImageVector.Builder.statusStrokePath(
    block: androidx.compose.ui.graphics.vector.PathBuilder.() -> Unit,
) {
    path(
        fill = SolidColor(Color.Transparent),
        fillAlpha = 0f,
        stroke = SolidColor(Color.Black),
        strokeLineWidth = STATUS_ICON_STROKE,
        strokeLineCap = StrokeCap.Round,
        strokeLineJoin = StrokeJoin.Round,
        pathFillType = PathFillType.NonZero,
    ) {
        block()
    }
}

@Composable
fun WordPracticeAlertTriangleIcon(
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = WordPracticeDimens.homeErrorHeroIconSize,
) {
    Icon(
        imageVector = alertTriangleIcon,
        contentDescription = null,
        tint = tint,
        modifier = modifier.size(size),
    )
}

private val alertTriangleIcon: ImageVector by lazy {
    ImageVector.Builder(
        name = "AlertTriangle",
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 24f,
        viewportHeight = 24f,
    ).apply {
        statusStrokePath {
            moveTo(10.29f, 3.86f)
            lineTo(1.82f, 18f)
            arcToRelative(2f, 2f, 0f, false, false, 1.71f, 3f)
            horizontalLineToRelative(16.94f)
            arcToRelative(2f, 2f, 0f, false, false, 1.71f, -3f)
            lineTo(13.71f, 3.86f)
            arcToRelative(2f, 2f, 0f, false, false, -3.42f, 0f)
            close()
        }
        statusStrokePath {
            moveTo(12f, 9f)
            verticalLineToRelative(4f)
        }
        statusStrokePath {
            moveTo(12f, 17f)
            horizontalLineToRelative(0.01f)
        }
    }.build()
}