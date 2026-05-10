package com.mentormindapp.mentormind.ui.components.publish

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.background
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.imageCrop.CroppedImagePreview
import com.mentormindapp.mentormind.ui.components.imageCrop.ImageCropUiModel
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun PublishImagePickerBox(
    imageUri: String,
    crop: ImageCropUiModel,
    onClick: () -> Unit,
    onChangeImageClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val hasImage = imageUri.isNotBlank()

    PublishBoxContainer(
        modifier = modifier,
        height = if (hasImage) 96.dp else 44.dp,
        color = PublishBoxColor.Peach,
        contentAlignment = Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onClick)
                .then(
                    if (hasImage) {
                        Modifier.fillMaxSize()
                    } else {
                        Modifier.padding(horizontal = Spacing.S)
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            if (hasImage) {
                CroppedImagePreview(
                    imageUri = imageUri,
                    crop = crop,
                    contentDescription = "Vista previa de imagen",
                    modifier = Modifier.fillMaxSize(),
                )

                Row(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.82f))
                        .padding(horizontal = Spacing.S, vertical = Spacing.XXS),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Tocar para ajustar",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Box(modifier = Modifier.width(Spacing.XS))

                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Imagen seleccionada",
                            modifier = Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    IconButton(
                        modifier = Modifier.size(28.dp),
                        onClick = onChangeImageClick
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Cambiar imagen",
                            modifier = Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Imagen",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Icon(
                        painter = painterResource(R.drawable.ic_clip),
                        contentDescription = "Seleccionar imagen",
                        modifier = Modifier.size(22.dp),
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PublishImagePickerBoxPreview() {
    MentorMindTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            PublishImagePickerBox(
                imageUri = "",
                crop = ImageCropUiModel.Default,
                onClick = {},
                onChangeImageClick = {}
            )

            PublishImagePickerBox(
                imageUri = "local-preview://selected-image",
                crop = ImageCropUiModel(zoom = 1.2f, focusX = 0.4f, focusY = 0.5f),
                onClick = {},
                onChangeImageClick = {},
                modifier = Modifier.padding(top = Spacing.S)
            )
        }
    }
}
