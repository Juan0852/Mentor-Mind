package com.mentormindapp.mentormind.ui.components.courseCard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun CourseCard(
    model: CourseCardUiModel,
    selected: Boolean,
    onClick: () -> Unit,
    onRemoveClick: (() -> Unit)? = null
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clickable(onClick = onClick),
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
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = "Elemento seleccionado",
                tint = if (selected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline,
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .padding(4.dp)
                    .background(
                        color = Color.Transparent,
                        shape = CircleShape
                    )
                    .size(24.dp)
            )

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
                    color = MaterialTheme.colorScheme.onSurfaceVariant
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
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            if (onRemoveClick != null) {
                IconButton(onClick = onRemoveClick) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Eliminar articulo",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CourseCardPreview() {
    MentorMindTheme {
        CourseCard(
            model = CourseCardUiModel(
                id = "1",
                image = R.drawable.image_product,
                title = "Curso de Kotlin Avanzado",
                authorName = "Juan Perez",
                formattedPrice = "14,99 EUR",
                technologyText = "Kotlin",
                technologyIcon = R.drawable.badge_language_java
            ),
            onClick = {},
            selected = false
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SelectedCourseCardPreview() {
    MentorMindTheme {
        CourseCard(
            model = CourseCardUiModel(
                id = "1",
                image = R.drawable.image_product,
                title = "Curso de Kotlin Avanzado",
                authorName = "Juan Perez",
                formattedPrice = "14,99 EUR",
                technologyText = "Kotlin",
                technologyIcon = R.drawable.badge_language_java
            ),
            onClick = {},
            selected = true,
            onRemoveClick = {}
        )
    }
}
