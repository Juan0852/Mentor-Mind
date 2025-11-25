package com.mentormindapp.mentormind.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun ButtonsSocialMedia(
    spacer: Dp
) {
    Row {
        ButtonSocialMedia(
            modifier = Modifier.padding(10.dp),
            icon = painterResource(R.drawable.icon_google)
        )

        Spacer(modifier = Modifier.height(spacer))

        ButtonSocialMedia(
            modifier = Modifier.padding(10.dp),
            icon = painterResource(R.drawable.icon_facebook)
        )
    }
}

@Preview(showBackground = true)
@Composable

fun SocialLoginButtonsPreview() {

    MentorMindTheme {
        ButtonsSocialMedia(
            spacer = Spacing.M
        )
    }
}