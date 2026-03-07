package com.mentormindapp.mentormind.ui.components.buttons

import androidx.compose.foundation.layout.size
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.res.painterResource
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme

@Composable
fun SocialMediaButton(
    icon: Painter,
    contentDescription: String,
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    val iconSize = size * 0.58f

    FilledTonalIconButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.size(size),
        colors = IconButtonDefaults.filledTonalIconButtonColors(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary,
            disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
            disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    ) {
        Icon(
            painter = icon,
            contentDescription = contentDescription,
            modifier = Modifier.size(iconSize)
        )
    }
}


@Preview(showBackground = true)
@Composable
private fun SocialMediaButtonPreview() {
    MentorMindTheme {
        SocialMediaButton(
            icon = painterResource(R.drawable.ic_google),
            contentDescription = "Iniciar sesión con Google",
            onClick = {}
        )
    }
}
