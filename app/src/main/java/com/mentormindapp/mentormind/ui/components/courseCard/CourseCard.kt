package com.mentormindapp.mentormind.ui.components.courseCard

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassTimeline
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassUiModel
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun CourseCard(
    model: CourseCardUiModel,
    selected: Boolean,
    onClick: () -> Unit,
    isExpanded: Boolean = false,
    onExpandClick: () -> Unit = {},
    onRemoveClick: (() -> Unit)? = null
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable(enabled = model.isAvailable, onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (selected) 6.dp else 1.dp
        ),
        border = if (selected) {
            CardDefaults.outlinedCardBorder(enabled = true).copy(
                width = 2.dp,
                brush = SolidColor(MaterialTheme.colorScheme.secondary)
            )
        } else {
            null
        }
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = if (selected) {
                        "Elemento seleccionado"
                    } else {
                        "Elemento sin seleccionar"
                    },
                    tint = if (selected) {
                        MaterialTheme.colorScheme.secondary
                    } else {
                        MaterialTheme.colorScheme.outline
                    },
                    modifier = Modifier.size(24.dp)
                )

                Spacer(Modifier.width(Spacing.XS))

                Image(
                    painter = painterResource(id = model.image),
                    contentDescription = "Portada de ${model.title}",
                    modifier = Modifier
                        .size(100.dp, 150.dp)
                        .clip(MaterialTheme.shapes.extraSmall),
                    contentScale = ContentScale.Crop
                )

                Spacer(Modifier.width(16.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = model.title,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        text = "Por ${model.authorName}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (model.availabilityLabel != null) {
                        Spacer(Modifier.height(Spacing.XS))
                        CourseAvailabilityChip(
                            label = model.availabilityLabel,
                            isAvailable = model.isAvailable
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = model.technologyIcon),
                            contentDescription = "Icono de tecnologia ${model.technologyText}",
                            modifier = Modifier.size(24.dp)
                        )

                        Spacer(Modifier.width(8.dp))

                        Text(
                            text = model.formattedPrice,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                }

                Spacer(Modifier.width(Spacing.S))

                Column(
                    modifier = Modifier.width(44.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(Spacing.S)
                ) {
                    IconButton(
                        modifier = Modifier.size(44.dp),
                        onClick = onExpandClick
                    ) {
                        Icon(
                            imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = if (isExpanded) "Ocultar detalles" else "Ver detalles",
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    if (onRemoveClick != null) {
                        IconButton(
                            modifier = Modifier.size(44.dp),
                            onClick = onRemoveClick
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Eliminar articulo",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(
                    modifier = Modifier.padding(top = Spacing.M),
                    verticalArrangement = Arrangement.spacedBy(Spacing.S)
                ) {
                    Text(
                        text = model.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    CourseClassTimeline(
                        classes = model.classPlan,
                        highlightColor = MaterialTheme.colorScheme.tertiary
                    )
                }
            }
        }
    }
}

@Composable
private fun CourseAvailabilityChip(
    label: String,
    isAvailable: Boolean
) {
    val chipColor = if (isAvailable) {
        MaterialTheme.colorScheme.tertiary
    } else {
        MaterialTheme.colorScheme.error
    }

    Box(
        modifier = Modifier
            .clip(MaterialTheme.shapes.small)
            .background(chipColor.copy(alpha = 0.16f))
            .padding(horizontal = Spacing.S, vertical = Spacing.XXS)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = chipColor
        )
    }
}

@Preview(showBackground = true, name = "Sin seleccionar cerrado")
@Composable
private fun CourseCardUnselectedCollapsedPreview() {
    MentorMindTheme {
        CourseCard(
            model = CourseCardUiModel(
                id = "1",
                image = R.drawable.image_product,
                title = "Curso de Kotlin Avanzado",
                authorName = "Juan Perez",
                description = "Aprende patrones modernos para construir features Android mantenibles.",
                classPlan = previewClassPlan,
                formattedPrice = "14,99 EUR",
                technologyText = "Kotlin",
                technologyIcon = R.drawable.badge_language_java,
                availabilityLabel = "Disponible"
            ),
            onClick = {},
            selected = false,
            isExpanded = false,
            onExpandClick = {},
            onRemoveClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Sin seleccionar expandido")
@Composable
private fun CourseCardUnselectedExpandedPreview() {
    MentorMindTheme {
        CourseCard(
            model = previewCourseCard,
            onClick = {},
            selected = false,
            isExpanded = true,
            onExpandClick = {},
            onRemoveClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Seleccionado cerrado")
@Composable
private fun CourseCardSelectedCollapsedPreview() {
    MentorMindTheme {
        CourseCard(
            model = previewCourseCard,
            onClick = {},
            selected = true,
            isExpanded = false,
            onExpandClick = {},
            onRemoveClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Seleccionado expandido")
@Composable
private fun CourseCardSelectedExpandedPreview() {
    MentorMindTheme {
        CourseCard(
            model = previewCourseCard,
            onClick = {},
            selected = true,
            isExpanded = true,
            onExpandClick = {},
            onRemoveClick = {}
        )
    }
}

private val previewClassPlan = listOf(
    CourseClassUiModel("Fundamentos Android", isReached = true),
    CourseClassUiModel("Arquitectura UI", isMainClass = false, isReached = true),
    CourseClassUiModel("Estado y navegacion"),
    CourseClassUiModel("Testing de features", isMainClass = false)
)

private val previewCourseCard = CourseCardUiModel(
    id = "1",
    image = R.drawable.image_product,
    title = "Curso de Kotlin Avanzado",
    authorName = "Juan Perez",
    description = "Aprende patrones modernos para construir features Android mantenibles.",
    classPlan = previewClassPlan,
    formattedPrice = "14,99 EUR",
    technologyText = "Kotlin",
    technologyIcon = R.drawable.badge_language_java,
    availabilityLabel = "Disponible"
)
