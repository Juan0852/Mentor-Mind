package com.mentormindapp.mentormind.ui.components.publish

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.mentormindapp.mentormind.ui.screens.publish.enums.PublishPostType
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun PublishPostTypeDialog(
    onPostTypeSelected: (PublishPostType) -> Unit,
    onDismissWithoutSelection: () -> Unit = {}
) {
    Dialog(
        onDismissRequest = onDismissWithoutSelection
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.extraLarge,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(Spacing.L),
                verticalArrangement = Arrangement.spacedBy(Spacing.M)
            ) {
                Text(
                    text = "Tipo de publicación",
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )

                Column(
                    verticalArrangement = Arrangement.spacedBy(Spacing.S)
                ) {
                    PublishPostTypeOption(
                        title = "Comunidad",
                        description = "Pregunta, logro, proyecto o recurso para el feed.",
                        selectedColor = MaterialTheme.colorScheme.primary,
                        onClick = { onPostTypeSelected(PublishPostType.COMMUNITY_POST) }
                    )

                    PublishPostTypeOption(
                        title = "Curso",
                        description = "Crea un curso con precio, cupos y plan de clases.",
                        selectedColor = MaterialTheme.colorScheme.secondary,
                        onClick = { onPostTypeSelected(PublishPostType.COURSE_ANNOUNCEMENT) }
                    )
                }
            }
        }
    }
}

@Composable
private fun PublishPostTypeOption(
    title: String,
    description: String,
    selectedColor: Color,
    onClick: () -> Unit
) {
    val optionShape = RoundedCornerShape(12.dp)

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(optionShape)
            .background(selectedColor.copy(alpha = 0.10f))
            .border(
                width = 1.dp,
                brush = SolidColor(selectedColor.copy(alpha = 0.58f)),
                shape = optionShape
            )
            .clickable(onClick = onClick)
            .padding(horizontal = Spacing.M, vertical = Spacing.S)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.XXS)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PublishPostTypeDialogPreview() {
    MentorMindTheme {
        PublishPostTypeDialog(
            onPostTypeSelected = {},
            onDismissWithoutSelection = {}
        )
    }
}
