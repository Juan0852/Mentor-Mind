package com.mentormindapp.mentormind.ui.components.imageCrop

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.window.Dialog
import com.mentormindapp.mentormind.ui.components.buttons.MMButtonType
import com.mentormindapp.mentormind.ui.components.buttons.MentorMindButton
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun ImageCropDialog(
    imageUri: String?,
    crop: ImageCropUiModel,
    onCropChange: (ImageCropUiModel) -> Unit,
    onDismissRequest: () -> Unit,
    onConfirmClick: () -> Unit
) {
    Dialog(onDismissRequest = onDismissRequest) {
        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier.padding(Spacing.M),
                verticalArrangement = Arrangement.spacedBy(Spacing.S)
            ) {
                Text(
                    text = "Ajustar imagen",
                    modifier = Modifier.fillMaxWidth(),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                CroppedImagePreview(
                    imageUri = imageUri,
                    crop = crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f),
                    contentDescription = "Recorte de imagen"
                )

                CropSlider(
                    label = "Zoom",
                    value = crop.zoom,
                    valueRange = 1f..2.4f,
                    onValueChange = { value ->
                        onCropChange(crop.copy(zoom = value))
                    }
                )

                CropSlider(
                    label = "Horizontal",
                    value = crop.focusX,
                    valueRange = 0f..1f,
                    onValueChange = { value ->
                        onCropChange(crop.copy(focusX = value))
                    }
                )

                CropSlider(
                    label = "Vertical",
                    value = crop.focusY,
                    valueRange = 0f..1f,
                    onValueChange = { value ->
                        onCropChange(crop.copy(focusY = value))
                    }
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.S)
                ) {
                    MentorMindButton(
                        text = "Cancelar",
                        type = MMButtonType.Secondary,
                        modifier = Modifier.weight(1f),
                        onClick = onDismissRequest
                    )

                    MentorMindButton(
                        text = "Guardar",
                        type = MMButtonType.Primary,
                        modifier = Modifier.weight(1f),
                        onClick = onConfirmClick
                    )
                }
            }
        }
    }
}

@Composable
private fun CropSlider(
    label: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    onValueChange: (Float) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(Spacing.XXS)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Slider(
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ImageCropDialogPreview() {
    MentorMindTheme {
        ImageCropDialog(
            imageUri = "local-preview://selected-image",
            crop = ImageCropUiModel(zoom = 1.2f, focusX = 0.35f, focusY = 0.5f),
            onCropChange = {},
            onDismissRequest = {},
            onConfirmClick = {}
        )
    }
}
