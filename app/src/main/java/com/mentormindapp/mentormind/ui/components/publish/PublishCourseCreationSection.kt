package com.mentormindapp.mentormind.ui.components.publish

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassTimeline
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassUiModel
import com.mentormindapp.mentormind.ui.components.imageCrop.ImageCropUiModel
import com.mentormindapp.mentormind.ui.components.textFields.MentorMindTextField
import com.mentormindapp.mentormind.ui.screens.publish.PublishCourseClassForm
import com.mentormindapp.mentormind.ui.screens.publish.PublishCourseClassType
import com.mentormindapp.mentormind.ui.screens.publish.PublishFormState
import com.mentormindapp.mentormind.ui.screens.publish.PublishRunDay
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun PublishCourseCreationSection(
    form: PublishFormState,
    imageUri: String,
    imageCrop: ImageCropUiModel,
    onImageClick: () -> Unit,
    onChangeImageClick: () -> Unit,
    description: String,
    onDescriptionChanged: (String) -> Unit,
    onPriceChanged: (String) -> Unit,
    onMaxParticipantsChanged: (String) -> Unit,
    onAddCourseClassClick: () -> Unit,
    onRemoveCourseClassClick: (String) -> Unit,
    onCourseClassChanged: (PublishCourseClassForm) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(Spacing.M)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(Spacing.XS)) {
            Text(
                text = "CREAR CURSO",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Define precio, cupos máximos de 10 y el plan que verán en feed, catálogo y carrito.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        PublishImagePickerBox(
            imageUri = imageUri,
            crop = imageCrop,
            onClick = onImageClick,
            onChangeImageClick = onChangeImageClick,
            modifier = Modifier.fillMaxWidth()
        )

        PublishDescriptionInput(
            value = description,
            onValueChange = onDescriptionChanged,
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.S)
        ) {
            PublishPriceInput(
                value = form.price,
                onValueChange = onPriceChanged,
                modifier = Modifier.weight(1f)
            )
            PublishNumberInput(
                value = form.maxParticipants,
                placeholder = "Cupos máx. 10",
                onValueChange = onMaxParticipantsChanged,
                modifier = Modifier.weight(1f)
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(Spacing.S)) {
            Text(
                text = "Plan de estudio",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            form.courseClasses.forEachIndexed { index, courseClass ->
                PublishCourseClassEditor(
                    orderIndex = index + 1,
                    courseClass = courseClass,
                    onRemoveClick = { onRemoveCourseClassClick(courseClass.id) },
                    onCourseClassChanged = onCourseClassChanged
                )
            }

            OutlinedButton(
                onClick = onAddCourseClassClick,
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null
                )
                Text(text = "Agregar clase")
            }
        }

        if (form.courseClasses.isNotEmpty()) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(Spacing.M),
                    verticalArrangement = Arrangement.spacedBy(Spacing.S)
                ) {
                    Text(
                        text = "Preview del timeline",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    CourseClassTimeline(
                        classes = form.courseClasses.map { courseClass ->
                            CourseClassUiModel(
                                title = courseClass.title.ifBlank { "Clase sin título" },
                                isMainClass = courseClass.type == PublishCourseClassType.PRIMARY,
                                isReached = true
                            )
                        },
                        highlightColor = MaterialTheme.colorScheme.tertiary
                    )
                }
            }
        }
    }
}

@Composable
private fun PublishCourseClassEditor(
    orderIndex: Int,
    courseClass: PublishCourseClassForm,
    onRemoveClick: () -> Unit,
    onCourseClassChanged: (PublishCourseClassForm) -> Unit
) {
    if (courseClass.isSaved) {
        PublishSavedCourseClassRow(
            orderIndex = orderIndex,
            courseClass = courseClass,
            onEditClick = {
                onCourseClassChanged(courseClass.copy(isSaved = false))
            },
            onRemoveClick = onRemoveClick
        )
        return
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.M),
            verticalArrangement = Arrangement.spacedBy(Spacing.S)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Clase $orderIndex",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.secondary
                )
                IconButton(onClick = onRemoveClick) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Eliminar clase",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            MentorMindTextField(
                value = courseClass.title,
                onValueChange = { title ->
                    onCourseClassChanged(courseClass.copy(title = title, isSaved = false))
                },
                placeholder = "Título de la clase"
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.S)
            ) {
                PublishDropdownInput(
                    value = courseClass.runDay.label,
                    contentDescription = "Seleccionar día",
                    modifier = Modifier.weight(1f)
                ) { closeMenu ->
                    PublishRunDay.entries.forEach { day ->
                        DropdownMenuItem(
                            text = { Text(text = day.label) },
                            onClick = {
                                onCourseClassChanged(courseClass.copy(runDay = day, isSaved = false))
                                closeMenu()
                            }
                        )
                    }
                }

                PublishDropdownInput(
                    value = courseClass.type.label,
                    contentDescription = "Seleccionar tipo de clase",
                    modifier = Modifier.weight(1f)
                ) { closeMenu ->
                    PublishCourseClassType.entries.forEach { type ->
                        DropdownMenuItem(
                            text = { Text(text = type.label) },
                            onClick = {
                                onCourseClassChanged(courseClass.copy(type = type, isSaved = false))
                                closeMenu()
                            }
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.S)
            ) {
                PublishTimeWheelField(
                    label = "Inicio",
                    value = courseClass.startTime,
                    onValueSelected = { startTime ->
                        onCourseClassChanged(courseClass.copy(startTime = startTime, isSaved = false))
                    },
                    modifier = Modifier.weight(1f)
                )
                PublishTimeWheelField(
                    label = "Fin",
                    value = courseClass.endTime,
                    onValueSelected = { endTime ->
                        onCourseClassChanged(courseClass.copy(endTime = endTime, isSaved = false))
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            MentorMindTextField(
                value = courseClass.description,
                onValueChange = { description ->
                    onCourseClassChanged(courseClass.copy(description = description, isSaved = false))
                },
                placeholder = "Descripción de la sesión"
            )

            OutlinedButton(
                onClick = {
                    onCourseClassChanged(courseClass.copy(isSaved = true))
                },
                enabled = courseClass.isValid,
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.large
            ) {
                Text(text = "Guardar clase")
            }
        }
    }
}

@Composable
private fun PublishSavedCourseClassRow(
    orderIndex: Int,
    courseClass: PublishCourseClassForm,
    onEditClick: () -> Unit,
    onRemoveClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onEditClick),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = Spacing.M, vertical = Spacing.S),
            horizontalArrangement = Arrangement.spacedBy(Spacing.S),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "$orderIndex",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.tertiary
            )
            Text(
                text = courseClass.title.ifBlank { "Clase sin título" },
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1
            )
            Text(
                text = courseClass.type.label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            TextButton(onClick = onEditClick) {
                Text(text = "Editar")
            }
            IconButton(onClick = onRemoveClick) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar clase",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun PublishTimeWheelField(
    label: String,
    value: String,
    onValueSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(Spacing.XS)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        PublishTimeWheel(
            selectedTime = value.ifBlank { TimeOptions.first() },
            onTimeSelected = onValueSelected
        )
    }
}

@Composable
private fun PublishTimeWheel(
    selectedTime: String,
    onTimeSelected: (String) -> Unit
) {
    val selectedIndex = TimeOptions.indexOf(selectedTime).coerceAtLeast(0)
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = (selectedIndex - 1).coerceAtLeast(0))

    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxWidth()
            .height(108.dp)
            .clip(MaterialTheme.shapes.large)
            .background(MaterialTheme.colorScheme.surface)
    ) {
        items(TimeOptions) { time ->
            val isSelected = time == selectedTime

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(36.dp)
                    .clickable { onTimeSelected(time) },
                color = if (isSelected) {
                    MaterialTheme.colorScheme.tertiary.copy(alpha = 0.18f)
                } else {
                    MaterialTheme.colorScheme.surface
                }
            ) {
                Text(
                    text = time,
                    modifier = Modifier.padding(vertical = 8.dp),
                    style = if (isSelected) {
                        MaterialTheme.typography.titleSmall
                    } else {
                        MaterialTheme.typography.labelMedium
                    },
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.tertiary
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    },
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun PublishNumberInput(
    value: String,
    placeholder: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    keyboardType: KeyboardType = KeyboardType.Number
) {
    PublishBoxContainer(
        modifier = modifier,
        height = 44.dp,
        color = PublishBoxColor.Peach,
        contentAlignment = Alignment.CenterStart
    ) {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Spacing.S),
            singleLine = true,
            textStyle = MaterialTheme.typography.labelMedium.copy(
                color = MaterialTheme.colorScheme.onSurface
            ),
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            decorationBox = { innerTextField ->
                if (value.isBlank()) {
                    Text(
                        text = placeholder,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                innerTextField()
            }
        )
    }
}

@Composable
private fun PublishDropdownInput(
    value: String,
    contentDescription: String,
    modifier: Modifier = Modifier,
    menuContent: @Composable (closeMenu: () -> Unit) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    PublishBoxContainer(
        modifier = modifier,
        height = 44.dp,
        color = PublishBoxColor.Peach,
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true }
                .padding(horizontal = Spacing.S),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = contentDescription,
                tint = MaterialTheme.colorScheme.onSurface
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            shape = MaterialTheme.shapes.medium,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            menuContent { expanded = false }
        }
    }
}

private val TimeOptions: List<String> = (6..22).flatMap { hour ->
    listOf("%02d:00".format(hour), "%02d:30".format(hour))
}

@Preview(showBackground = true, widthDp = 390, heightDp = 760)
@Composable
private fun PublishCourseCreationSectionPreview() {
    MentorMindTheme {
        PublishCourseCreationSection(
            form = PublishFormState(
                price = "49.99",
                maxParticipants = "10",
                courseClasses = listOf(
                    PublishCourseClassForm(
                        id = "1",
                        title = "Clase 1 - Introducción, variables y tipos",
                        startTime = "10:00",
                        endTime = "11:30",
                        type = PublishCourseClassType.PRIMARY,
                        description = "Primera sesión del núcleo del curso.",
                        isSaved = true
                    ),
                    PublishCourseClassForm(
                        id = "2",
                        title = "Práctica de variables y operadores",
                        runDay = PublishRunDay.WEDNESDAY,
                        startTime = "10:00",
                        endTime = "11:00",
                        type = PublishCourseClassType.SECONDARY,
                        description = "Sesión de repaso y ejercicios."
                    )
                )
            ),
            imageUri = "local-preview://selected-image",
            imageCrop = ImageCropUiModel.Default,
            onImageClick = {},
            onChangeImageClick = {},
            description = "Aprende Java desde lo básico hasta herencia y polimorfismo en 8 semanas.",
            onDescriptionChanged = {},
            onPriceChanged = {},
            onMaxParticipantsChanged = {},
            onAddCourseClassClick = {},
            onRemoveCourseClassClick = {},
            onCourseClassChanged = {},
            modifier = Modifier.padding(Spacing.M)
        )
    }
}
