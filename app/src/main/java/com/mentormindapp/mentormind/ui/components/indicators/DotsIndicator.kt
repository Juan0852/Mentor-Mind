package com.mentormindapp.mentormind.ui.components.indicators

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun DotsIndicator(
    total: Int,
    current: Int,
    modifier: Modifier = Modifier,
    dotWidth: Dp = 8.dp,
    selectedDotWidth: Dp = 20.dp,
    dotHeight: Dp = 8.dp,
    spacing: Dp = 8.dp
) {
    if (total <= 0) return

    val safeCurrent = current.coerceIn(0, total - 1)

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center
    ) {
        repeat(total) { index ->

            val width by animateDpAsState(
                targetValue = if (index == safeCurrent) selectedDotWidth else dotWidth,
                label = "DotWidthAnimation"
            )

            val color =
                if (index == safeCurrent)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.onSurfaceVariant

            Box(
                modifier = Modifier
                    .height(dotHeight)
                    .width(width)
                    .clip(RoundedCornerShape(percent = 50))
                    .background(color)
            )

            if (index != total - 1) {
                Spacer(modifier = Modifier.width(spacing))
            }
        }
    }
}


@Preview(
    name = "DotsIndicator – 3 dots (middle selected)",
    showBackground = true
)
@Composable
private fun DotsIndicatorPreview() {
    MentorMindTheme {
        DotsIndicator(
            total = 10,
            current = 5
        )
    }
}
