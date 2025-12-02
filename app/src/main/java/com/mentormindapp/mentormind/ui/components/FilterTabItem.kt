package com.mentormindapp.mentormind.ui.components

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
import com.mentormindapp.mentormind.domain.model.FilterTab


@Composable
 fun FilterTabItem(
    tab: FilterTab,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor by animateColorAsState(
        targetValue = if (isSelected) {
            MaterialTheme.colorScheme.tertiary
        } else {
            Color.Transparent    //CAMBIAR
        },
        animationSpec = tween(durationMillis = 200),
        label = "tab_background"
    )

    val textColor by animateColorAsState(
        targetValue = if (isSelected) {
            Color.White   //CAMBIAR
        } else {
            Color(0xFFBDBDBD)   //CAMBIAR
        },
        animationSpec = tween(durationMillis = 200),
        label = "tab_text_color"
    )

    Surface(
        onClick = onClick,
        modifier = modifier
            .padding(horizontal = 4.dp, vertical = 8.dp)
            .clip(MaterialTheme.shapes.medium),
        color = backgroundColor,
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = tab.label,
                style = MaterialTheme.typography.titleSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = textColor,
            )

        }
    }
}

