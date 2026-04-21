package com.mentormindapp.mentormind.ui.components.bottomBar2

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.layout.size
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.theme.FabShape
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun ToggleableFab(
    isSelected: Boolean,
    onClickAction: () -> Unit
) {
    val selectedFabColor = MaterialTheme.colorScheme.secondary
    val defaultFabColor = MaterialTheme.colorScheme.tertiary

    val containerColor by animateColorAsState(
        targetValue = if (isSelected) selectedFabColor else defaultFabColor,
        label = "FabColorAnimation"
    )

    FloatingActionButton(
        onClick = onClickAction,
        containerColor = containerColor,
        shape = FabShape,
        elevation = FloatingActionButtonDefaults.elevation()
    ) {
        Icon(
            modifier = Modifier.size(28.dp),
            painter = painterResource(id = R.drawable.ic_plus),
            contentDescription = if (isSelected) "Activo" else "Agregar"
        )
    }
}

@Preview
@Composable
fun ToggleableFabPreview() {
    var isFabSelected by remember { mutableStateOf(true) }

    MentorMindTheme {
        ToggleableFab(
            isSelected = isFabSelected,
            onClickAction = { isFabSelected = !isFabSelected }
        )
    }
}
