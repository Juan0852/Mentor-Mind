package com.mentormindapp.mentormind.ui.components.bottomBar

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun CutoutButton(
    modifier: Modifier = Modifier,
    iconRes: Int,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    val selectedColor = MaterialTheme.colorScheme.secondary
    val defaultColor = MaterialTheme.colorScheme.onSurfaceVariant

    val bgColor by animateColorAsState(
        targetValue = if (isSelected) selectedColor else defaultColor,
        label = "CutoutButtonAnimation"
    )

    Box(
        modifier = modifier
            .size(48.dp)                     // Ajusta el tamaño que quieras
            .clip(CircleShape)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            tint = bgColor,
            modifier = Modifier.size(30.dp)
        )
    }
}

@Preview
@Composable
fun CutoutButtonPreview() {
    MentorMindTheme {
        Row (modifier = Modifier.background(MaterialTheme.colorScheme.background)){
            var selected by remember { mutableStateOf(false) }

            CutoutButton(
                iconRes = R.drawable.ic_profile,
                isSelected = selected,
                onClick = { selected = !selected }
            )
            CutoutButton(
                iconRes = R.drawable.ic_home,
                isSelected = selected,
                onClick = { selected = !selected }
            )
        }
    }
}

