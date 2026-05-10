package com.mentormindapp.mentormind.ui.components.courseTimeline

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class CourseClassUiModel(
    val title: String,
    val isMainClass: Boolean = true,
    val isReached: Boolean = false
)

@Composable
fun CourseClassTimeline(
    classes: List<CourseClassUiModel>,
    highlightColor: Color? = null
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        classes.forEachIndexed { index, courseClass ->
            CourseTimelineItem(
                courseClass = courseClass,
                hasNext = index < classes.lastIndex,
                highlightColor = highlightColor
            )
        }
    }
}

@Composable
private fun CourseTimelineItem(
    courseClass: CourseClassUiModel,
    hasNext: Boolean,
    highlightColor: Color?
) {
    val activeColor = highlightColor ?: MaterialTheme.colorScheme.secondary
    val inactiveColor = MaterialTheme.colorScheme.outlineVariant
    val dotColor = if (courseClass.isReached) activeColor else inactiveColor
    val dotSize = if (courseClass.isMainClass) 14.dp else 8.dp
    val lineHeight = if (courseClass.isMainClass) 30.dp else 22.dp

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Column(
            modifier = Modifier.width(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(2.dp))

            Box(
                modifier = Modifier
                    .size(dotSize)
                    .clip(CircleShape)
                    .background(dotColor)
            )

            if (hasNext) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(lineHeight)
                        .background(dotColor)
                )
            }
        }

        Spacer(Modifier.width(8.dp))

        Text(
            text = courseClass.title,
            style = if (courseClass.isMainClass) {
                MaterialTheme.typography.bodyMedium
            } else {
                MaterialTheme.typography.bodySmall
            },
            color = if (courseClass.isMainClass) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
            fontWeight = if (courseClass.isMainClass) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}
