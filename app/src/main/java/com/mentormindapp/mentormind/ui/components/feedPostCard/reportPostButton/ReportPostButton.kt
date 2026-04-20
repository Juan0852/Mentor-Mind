package com.mentormindapp.mentormind.ui.components.feedPostCard.reportPostButton

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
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
fun     ReportPostButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .size(32.dp)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_flag),
            contentDescription = "Reportar publicación",
            modifier = Modifier.size(22.dp),
            contentScale = ContentScale.Fit,
            colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.tertiary)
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
