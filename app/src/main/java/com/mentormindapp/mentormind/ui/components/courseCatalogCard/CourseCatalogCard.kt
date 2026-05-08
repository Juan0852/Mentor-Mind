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
import androidx.compose.foundation.shape.CircleShape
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
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun CourseCatalogCard(
    model: CourseCatalogCardUiModel,
    isExpanded: Boolean,
    onExpandClick: () -> Unit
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

                    CourseClassTimeline(classes = model.classPlan)
                }
            }
        }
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

@Composable
private fun CourseClassTimeline(classes: List<CourseClassUiModel>) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        classes.forEachIndexed { index, courseClass ->
            CourseTimelineItem(
                courseClass = courseClass,
                hasNext = index < classes.lastIndex
            )
        }
    }
}

@Composable
private fun CourseTimelineItem(
    courseClass: CourseClassUiModel,
    hasNext: Boolean
) {
    val activeColor = MaterialTheme.colorScheme.secondary
    val inactiveColor = MaterialTheme.colorScheme.outlineVariant
    val dotColor = if (courseClass.isReached) activeColor else inactiveColor
    val dotSize = if (courseClass.isMainClass) 14.dp else 8.dp
    val lineHeight = if (courseClass.isMainClass) 30.dp else 22.dp

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Column(
            modifier = Modifier.width(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(dotSize)
                    .clip(CircleShape)
                    .background(dotColor)
            )

            if (hasNext) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .height(lineHeight)
                        .background(dotColor)
                )
            }
        }

        Spacer(Modifier.width(8.dp))

        Text(
            text = courseClass.title,
            style = if (courseClass.isMainClass) {
                MaterialTheme.typography.bodyMedium
            } else {
                MaterialTheme.typography.bodySmall
            },
            color = if (courseClass.isMainClass) {
                MaterialTheme.colorScheme.onSurface
            } else {
                MaterialTheme.colorScheme.onSurfaceVariant
            },
            fontWeight = if (courseClass.isMainClass) FontWeight.SemiBold else FontWeight.Normal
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
            onExpandClick = {}
        )
    }
}
