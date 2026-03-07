package com.mentormindapp.mentormind.ui.components.feedFilter

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.ui.theme.InactiveTabTextGray
import com.mentormindapp.mentormind.ui.theme.NeutralWhite

@Composable
fun FeedFilterTabItem(
    filter: FeedFilter,          // Enum del filtro (lleva el label)
    isSelected: Boolean,          // Indica si este tab está seleccionado
    onClick: () -> Unit,          // Notifica al padre que se ha pulsado
    modifier: Modifier = Modifier
) {

    // Color de fondo animado según selección
    val backgroundColor by animateColorAsState(
        targetValue = if (isSelected) {
            MaterialTheme.colorScheme.tertiary
        } else {
            Color.Transparent
        },
        animationSpec = tween(durationMillis = 200),
        label = "feed_filter_tab_background"
    )

    // Color del texto animado según selección
    val textColor by animateColorAsState(
        targetValue = if (isSelected) {
            NeutralWhite
        } else {
            InactiveTabTextGray
        },
        animationSpec = tween(durationMillis = 200),
        label = "feed_filter_tab_text_color"
    )

    // Contenedor Material clickeable
    Surface(
        onClick = onClick,
        modifier = modifier
            .padding(horizontal = 4.dp, vertical = 8.dp)
            .clip(MaterialTheme.shapes.medium),
        color = backgroundColor,
        shape = MaterialTheme.shapes.medium
    ) {

        // Contenedor interno para centrar el texto
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Texto obtenido directamente del enum
            Text(
                text = filter.label,
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = textColor
            )
        }
    }
}
