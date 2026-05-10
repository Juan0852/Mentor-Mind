package com.mentormindapp.mentormind.ui.components.imageCrop

import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import android.provider.MediaStore
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun CroppedImagePreview(
    imageUri: String?,
    crop: ImageCropUiModel,
    modifier: Modifier = Modifier,
    contentDescription: String?,
    @DrawableRes fallbackRes: Int = R.drawable.image_product
) {
    val context = LocalContext.current
    val density = LocalDensity.current
    var imageBitmap by remember(imageUri) { mutableStateOf<ImageBitmap?>(null) }

    LaunchedEffect(imageUri) {
        imageBitmap = imageUri
            ?.takeUnless { uri -> uri.startsWith("local-preview://") }
            ?.let { uri ->
                withContext(Dispatchers.IO) {
                    runCatching {
                        val parsedUri = Uri.parse(uri)

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                            ImageDecoder.decodeBitmap(
                                ImageDecoder.createSource(context.contentResolver, parsedUri)
                            )
                        } else {
                            @Suppress("DEPRECATION")
                            MediaStore.Images.Media.getBitmap(context.contentResolver, parsedUri)
                        }.asImageBitmap()
                    }.getOrNull()
                }
            }
    }

    BoxWithConstraints(
        modifier = modifier
            .clipToBounds()
            .background(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        val widthPx = with(density) { maxWidth.toPx() }
        val heightPx = with(density) { maxHeight.toPx() }
        val imageModifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                scaleX = crop.zoom
                scaleY = crop.zoom
                translationX = (0.5f - crop.focusX) * widthPx * crop.zoom
                translationY = (0.5f - crop.focusY) * heightPx * crop.zoom
            }

        if (imageBitmap != null) {
            Image(
                bitmap = imageBitmap!!,
                contentDescription = contentDescription,
                modifier = imageModifier,
                contentScale = ContentScale.Crop
            )
        } else {
            Image(
                painter = painterResource(id = fallbackRes),
                contentDescription = contentDescription,
                modifier = imageModifier,
                contentScale = ContentScale.Crop
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CroppedImagePreviewPreview() {
    MentorMindTheme {
        CroppedImagePreview(
            imageUri = "local-preview://selected-image",
            crop = ImageCropUiModel(zoom = 1.25f, focusX = 0.35f, focusY = 0.45f),
            modifier = Modifier.fillMaxSize(),
            contentDescription = "Preview"
        )
    }
}
