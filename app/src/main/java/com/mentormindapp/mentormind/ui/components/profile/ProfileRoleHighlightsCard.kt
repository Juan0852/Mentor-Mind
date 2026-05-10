package com.mentormindapp.mentormind.ui.components.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.mentormindapp.mentormind.ui.screens.profile.ProfileUi
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileRole
import com.mentormindapp.mentormind.ui.theme.NeutralWhite
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun ProfileRoleHighlightsCard(profile: ProfileUi) {
    val highlights = if (profile.role == ProfileRole.TEACHER) {
        listOf(
            "Cursos publicados" to profile.coursesPublished.toString(),
            "Reputación" to "${profile.points} pts",
            "Anuncios de curso" to profile.posts.count { post -> post.type == "COURSE_ANNOUNCEMENT" }.toString()
        )
    } else {
        listOf(
            "Preguntas" to profile.questionsCount.toString(),
            "Proyectos" to profile.projectsCount.toString(),
            "Lenguajes" to profile.languages.size.toString()
        )
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = NeutralWhite)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.M),
            verticalArrangement = Arrangement.spacedBy(Spacing.S)
        ) {
            Text(
                text = if (profile.role == ProfileRole.TEACHER) "PERFIL DE PROFESOR" else "PERFIL DE ESTUDIANTE",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            highlights.forEach { (label, value) ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = value,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
