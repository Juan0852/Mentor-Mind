package com.mentormindapp.mentormind.ui.components.publish

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.mentormindapp.mentormind.ui.components.buttons.MMButtonType
import com.mentormindapp.mentormind.ui.components.buttons.MentorMindButton
import com.mentormindapp.mentormind.ui.screens.publish.enums.PublishPostType
import com.mentormindapp.mentormind.ui.theme.HorizontalSpacerS
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun PublishPostTypeDialog(
    onPostTypeSelected: (PublishPostType) -> Unit
) {
    AlertDialog(
        onDismissRequest = {
            onPostTypeSelected(PublishPostType.COMMUNITY_POST)
        },
        title = {
            Text(
                text = "Tipo de publicación",
                modifier = Modifier.fillMaxWidth(),
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
        },
        text = {
            Text(
                text = "Elige si vas a publicar algo para la comunidad o anunciar un curso.",
                modifier = Modifier.fillMaxWidth(),
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
        },
        confirmButton = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                MentorMindButton(
                    text = PublishPostType.COMMUNITY_POST.label,
                    type = MMButtonType.Primary,
                    modifier = Modifier.widthIn(min = Spacing.XXL * 4),
                    onClick = { onPostTypeSelected(PublishPostType.COMMUNITY_POST) }
                )

                HorizontalSpacerS()

                MentorMindButton(
                    text = PublishPostType.COURSE_ANNOUNCEMENT.label,
                    type = MMButtonType.Primary,
                    modifier = Modifier.widthIn(min = Spacing.XXL * 4),
                    onClick = { onPostTypeSelected(PublishPostType.COURSE_ANNOUNCEMENT) }
                )
            }
        },
        dismissButton = {},
        shape = MaterialTheme.shapes.extraLarge,
        containerColor = MaterialTheme.colorScheme.surface
    )
}

@Preview(showBackground = true)
@Composable
private fun PublishPostTypeDialogPreview() {
    MentorMindTheme {
        PublishPostTypeDialog(
            onPostTypeSelected = {}
        )
    }
}
