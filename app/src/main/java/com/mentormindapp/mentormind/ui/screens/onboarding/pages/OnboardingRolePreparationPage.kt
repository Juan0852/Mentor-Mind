package com.mentormindapp.mentormind.ui.screens.onboarding.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.components.infoSelection.InfoSection
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.VerticalSpacerXL

@Composable
fun OnboardingRolePreparationPage() {
    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.mentor_mind_logo),
            contentDescription = "logo Mentor Mind",
            modifier = Modifier.padding(bottom = 24.dp)
        )

        InfoSection(
            title = "Decide cómo quieres usar MentorMind",
            description = "En MentorMind puedes aprender o enseñar, y cada rol ofrece experiencias distintas dentro de la comunidad."
        )

        VerticalSpacerXL()

        InfoSection(
            title = "¿No sabes cuál elegir?",
            description = "A continuación te mostraremos las diferencias entre ambos roles para que puedas decidir con calma cuál encaja mejor contigo."
        )

    }
}

@Preview
@Composable
fun OnboardingRolePreparationPagePreview() {
    MentorMindTheme {
        OnboardingRolePreparationPage()
    }
}

