package com.mentormindapp.mentormind.ui.components.imageCrop

data class ImageCropUiModel(
    val zoom: Float = 1f,
    val focusX: Float = 0.5f,
    val focusY: Float = 0.5f
) {
    companion object {
        val Default = ImageCropUiModel()
    }
}
