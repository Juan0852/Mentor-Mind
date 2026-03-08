package com.mentormindapp.mentormind.ui.components.roleSelectionOption

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Surface
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.buttons.MMButtonType
import com.mentormindapp.mentormind.ui.components.buttons.MentorMindButton
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import androidx.compose.ui.res.painterResource

@Composable
fun RoleSelectionOption(
    icon: Painter,
    label: String,
    modifier: Modifier = Modifier,
    isSelected: Boolean = false,
    onClick: () -> Unit
) {
    Column(
        modifier = modifier
            .border(
                width = if (isSelected) 2.dp else 0.dp,
                color = if (isSelected) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.tertiary.copy(alpha = 0f),
                shape = MaterialTheme.shapes.extraLarge
            )
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = icon,
            contentDescription = null,
            modifier = Modifier.size(96.dp),
            colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.secondary)
        )

        Spacer(modifier = Modifier.height(12.dp))

        MentorMindButton(
            text = label,
            type = MMButtonType.Primary,
            modifier = Modifier.fillMaxWidth(),
            onClick = onClick
        )
    }
}

@Preview(
    showSystemUi = true,
    device = Devices.PIXEL_7
)
@Composable
private fun RoleSelectionOptionStatesPreview() {
    MentorMindTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RoleSelectionOption(
                    icon = painterResource(id = R.drawable.ic_student),
                    label = "Estudiante",
                    modifier = Modifier.weight(1f),
                    isSelected = true
                ) {}

                RoleSelectionOption(
                    icon = painterResource(id = R.drawable.ic_teacher),
                    label = "Profesor",
                    modifier = Modifier.weight(1f),
                    isSelected = false
                ) {}
            }
        }
    }
}
