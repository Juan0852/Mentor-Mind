package com.mentormindapp.mentormind.ui.components.publish

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun PublishBoxContainer(
    modifier: Modifier = Modifier,
    height: Dp,
    width: Dp? = null,
    color: PublishBoxColor = PublishBoxColor.Gray,
    contentAlignment: Alignment = Alignment.TopStart,
    content: @Composable BoxScope.() -> Unit
) {
    val borderColor = when (color) {
        PublishBoxColor.Peach -> MaterialTheme.colorScheme.tertiary
        PublishBoxColor.Turquoise -> MaterialTheme.colorScheme.primary
        PublishBoxColor.Gray -> MaterialTheme.colorScheme.outlineVariant
        PublishBoxColor.Blue -> MaterialTheme.colorScheme.primary
    }

    val baseModifier = if (width == null) {
        modifier.fillMaxWidth()
    } else {
        modifier.width(width)
    }

    Box(
        modifier = baseModifier
            .height(height)
            .defaultMinSize(minHeight = height)
            .clip(MaterialTheme.shapes.small)
            .background(MaterialTheme.colorScheme.surface)
            .border(
                border = BorderStroke(width = 1.dp, color = borderColor),
                shape = MaterialTheme.shapes.small
            ),
        contentAlignment = contentAlignment,
        content = content
    )
}

@Preview(showBackground = true)
@Composable
private fun PublishBoxContainerPreview() {
    MentorMindTheme {
        PublishBoxContainer(
            height = 48.dp,
            color = PublishBoxColor.Peach
        ) {}
    }
}
