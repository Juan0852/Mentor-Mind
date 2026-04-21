package com.mentormindapp.mentormind.ui.components.publish

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.ui.screens.publish.enums.PublishCategory
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun PublishCategorySelector(
    categories: List<PublishCategory>,
    selectedCategory: PublishCategory?,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    onCategorySelected: (PublishCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    PublishBoxContainer(
        modifier = modifier,
        height = 44.dp,
        color = PublishBoxColor.Peach,
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onExpandedChange(true) }
                .padding(horizontal = Spacing.S),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = selectedCategory?.label ?: "Categoría",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            Icon(
                imageVector = Icons.Default.KeyboardArrowDown,
                contentDescription = "Abrir categorías",
                tint = MaterialTheme.colorScheme.onSurface
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { onExpandedChange(false) },
            shape = MaterialTheme.shapes.medium,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            categories.forEach { category ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = category.label,
                            style = MaterialTheme.typography.labelMedium
                        )
                    },
                    onClick = { onCategorySelected(category) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PublishCategorySelectorPreview() {
    MentorMindTheme {
        PublishCategorySelector(
            categories = PublishCategory.entries,
            selectedCategory = PublishCategory.PROJECT,
            expanded = false,
            onExpandedChange = {},
            onCategorySelected = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}
