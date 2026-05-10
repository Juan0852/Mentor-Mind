package com.mentormindapp.mentormind.ui.components.feedPostCard.reportPostButton

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun ReportPostButton(
    modifier: Modifier = Modifier,
    isReported: Boolean = false,
    onClick: () -> Unit
) {
    val tint = if (isReported) {
        MaterialTheme.colorScheme.onSurfaceVariant
    } else {
        MaterialTheme.colorScheme.tertiary
    }

    Box(
        modifier = modifier
            .size(32.dp)
            .background(
                color = if (isReported) {
                    MaterialTheme.colorScheme.surfaceVariant
                } else {
                    androidx.compose.ui.graphics.Color.Transparent
                },
                shape = CircleShape
            )
            .clickable(enabled = !isReported, onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_flag),
            contentDescription = if (isReported) {
                "Publicación reportada"
            } else {
                "Reportar publicación"
            },
            modifier = Modifier.size(22.dp),
            contentScale = ContentScale.Fit,
            colorFilter = ColorFilter.tint(tint)
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ReportPostButtonPreview() {
    MentorMindTheme {
        ReportPostButton(onClick = {})
    }
}
