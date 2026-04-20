package com.mentormindapp.mentormind.ui.components.feedPostCard

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun FeedAuthorRoleIcon(
    role: FeedAuthorRole,
    modifier: Modifier = Modifier
) {
    val iconRes = when (role) {
        FeedAuthorRole.TEACHER -> R.drawable.ic_teacher
        FeedAuthorRole.STUDENT -> R.drawable.ic_student
    }

    val contentDescription = when (role) {
        FeedAuthorRole.TEACHER -> "Profesor"
        FeedAuthorRole.STUDENT -> "Estudiante"
    }

    Image(
        painter = painterResource(id = iconRes),
        contentDescription = contentDescription,
        modifier = modifier.size(20.dp),
        contentScale = ContentScale.Fit,
        colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.secondary)
    )
}

@Preview(showBackground = true)
@Composable
private fun FeedAuthorRoleIconTeacherPreview() {
    MentorMindTheme {
        FeedAuthorRoleIcon(role = FeedAuthorRole.TEACHER)
    }
}

@Preview(showBackground = true)
@Composable
private fun FeedAuthorRoleIconStudentPreview() {
    MentorMindTheme {
        FeedAuthorRoleIcon(role = FeedAuthorRole.STUDENT)
    }
}
