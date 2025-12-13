package com.mentormindapp.mentormind.ui.components.uploadAttachmentBox


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun UploadAttachmentBox(
    hasFile: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .size(width = 108.dp, height = 84.dp)
                .clip(MaterialTheme.shapes.small)
                .background(
                    if (hasFile)
                        MaterialTheme.colorScheme.primaryContainer
                    else
                        MaterialTheme.colorScheme.surfaceVariant
                )
                .border(
                    width = if (hasFile) 2.dp else 1.dp,
                    color = if (hasFile)
                        MaterialTheme.colorScheme.primary
                    else
                        MaterialTheme.colorScheme.outline,
                    shape = MaterialTheme.shapes.small
                )
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center
        ) {

            if (hasFile) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Archivos recibidos",
                    modifier = Modifier.size(48.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            } else {
                Icon(
                    painter = painterResource(R.drawable.ic_clip),
                    contentDescription = "Subir archivos",
                    modifier = Modifier.size(48.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (hasFile)
                "Archivos recibidos"
            else
                "Aún no se han subido archivos",
            style = MaterialTheme.typography.labelMedium,
            color = if (hasFile)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}



@Preview(showBackground = true)
@Composable
fun PreviewUploadCertificationCard() {
    MentorMindTheme {
        UploadAttachmentBox(
            hasFile = true,
            modifier = Modifier.padding(16.dp),
            onClick = {}
        )
    }
}
@Preview(showBackground = true)
@Composable
fun PreviewUploadCertificationCard1() {
    MentorMindTheme {
        UploadAttachmentBox(
            hasFile = false,
            modifier = Modifier.padding(16.dp),
            onClick = {}
        )
    }
}