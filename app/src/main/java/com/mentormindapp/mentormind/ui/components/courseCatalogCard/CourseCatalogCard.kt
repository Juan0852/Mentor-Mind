package com.mentormindapp.mentormind.ui.components.courseCatalogCard

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.buttons.MMButtonType
import com.mentormindapp.mentormind.ui.components.buttons.MentorMindButton
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassTimeline
import com.mentormindapp.mentormind.ui.components.courseTimeline.CourseClassUiModel
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun CourseCatalogCard(
    model: CourseCatalogCardUiModel,
    isExpanded: Boolean,
    onExpandClick: () -> Unit,
    onMessagesClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isExpanded) 5.dp else 1.dp),
        border = if (isExpanded) {
            CardDefaults.outlinedCardBorder(enabled = true).copy(
                width = 1.dp,
                brush = SolidColor(MaterialTheme.colorScheme.secondary)
            )
        } else {
            null
        }
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(Spacing.S)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = model.image),
                    contentDescription = "Portada de ${model.title}",
                    modifier = Modifier
                        .size(100.dp, 150.dp)
                        .clip(MaterialTheme.shapes.extraSmall)
                        .background(MaterialTheme.colorScheme.secondaryContainer),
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

                    Spacer(Modifier.height(8.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(Spacing.XS)
                    ) {
                        CourseStatusChip(status = model.status)
                        Text(
                            text = "${model.currentParticipants}/${model.maxParticipants} estudiantes",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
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
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    NextClassBadge(
                        startsIn = model.nextClassStartsIn,
                        classTitle = model.nextClassTitle
                    )
                }

                IconButton(onClick = onExpandClick) {
                    Icon(
                        imageVector = if (isExpanded) Icons.Default.Remove else Icons.Default.Add,
                        contentDescription = if (isExpanded) "Contraer curso" else "Expandir curso",
                        tint = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            AnimatedVisibility(visible = isExpanded) {
                Column(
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

                    MentorMindButton(
                        text = when (model.status) {
                            CourseCatalogStatus.Enrolled,
                            CourseCatalogStatus.Owner -> "UNIRME A LA SALA"
                            CourseCatalogStatus.Full -> "CURSO LLENO"
                            CourseCatalogStatus.Available -> "VER SALA"
                        },
                        type = MMButtonType.Secondary,
                        enabled = model.status != CourseCatalogStatus.Full,
                        modifier = Modifier.fillMaxWidth(),
                        onClick = onMessagesClick
                    )
                }
            }
        }
    }
}

@Composable
private fun CourseStatusChip(status: CourseCatalogStatus) {
    val chipColor = when (status) {
        CourseCatalogStatus.Available -> MaterialTheme.colorScheme.tertiary
        CourseCatalogStatus.Full -> MaterialTheme.colorScheme.error
        CourseCatalogStatus.Enrolled -> MaterialTheme.colorScheme.secondary
        CourseCatalogStatus.Owner -> MaterialTheme.colorScheme.primary
    }

    Box(
        modifier = Modifier
            .clip(MaterialTheme.shapes.small)
            .background(chipColor.copy(alpha = 0.16f))
            .padding(horizontal = Spacing.S, vertical = Spacing.XXS)
    ) {
        Text(
            text = status.label,
            style = MaterialTheme.typography.labelSmall,
            color = chipColor,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun NextClassBadge(
    startsIn: String,
    classTitle: String
) {
    Column(
        modifier = Modifier
            .clip(MaterialTheme.shapes.small)
            .background(MaterialTheme.colorScheme.secondaryContainer)
            .padding(horizontal = 10.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = "Proxima clase empieza en $startsIn",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = classTitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CourseCatalogCardPreview() {
    MentorMindTheme {
        CourseCatalogCard(
            model = CourseCatalogCardUiModel(
                id = "android-compose",
                image = R.drawable.image_course_compose_seeder,
                title = "Android Compose desde cero",
                authorName = "MentorMind Team",
                description = "Aprende a construir interfaces modernas con estado, navegacion y componentes reutilizables.",
                formattedPrice = "24.99 EUR",
                currentParticipants = 8,
                maxParticipants = 10,
                status = CourseCatalogStatus.Enrolled,
                nextClassStartsIn = "02:15:00",
                nextClassTitle = "Estado y recomposicion",
                classPlan = listOf(
                    CourseClassUiModel("Fundamentos de Kotlin", isReached = true),
                    CourseClassUiModel("Sintaxis y funciones", isMainClass = false, isReached = true),
                    CourseClassUiModel("Android Compose desde cero", isReached = true),
                    CourseClassUiModel("Estado y recomposicion", isMainClass = false),
                    CourseClassUiModel("ViewModel y UI state")
                ),
                technologyText = "Java",
                technologyIcon = R.drawable.badge_language_java
            ),
            isExpanded = true,
            onExpandClick = {},
            onMessagesClick = {}
        )
    }
}
