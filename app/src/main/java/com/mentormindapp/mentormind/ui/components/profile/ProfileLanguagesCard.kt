package com.mentormindapp.mentormind.ui.components.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileProgrammingLanguage
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.NeutralWhite
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun ProfileLanguagesCard(languages: List<ProfileProgrammingLanguage>) {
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
                text = "LENGUAJES",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (languages.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(132.dp)
                        .clip(MaterialTheme.shapes.large)
                        .background(NeutralWhite)
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.outlineVariant,
                            shape = MaterialTheme.shapes.large
                        )
                        .padding(Spacing.M),
                    contentAlignment = Alignment.Center
                ) {
                    ProfileEmptyStateText(text = "Aún no ha agregado lenguajes.")
                }
            } else {
                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    val itemWidth = (maxWidth - (Spacing.S * 2)) / 3

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(Spacing.S)
                    ) {
                        languages.chunked(3).forEach { rowLanguages ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(Spacing.S)
                            ) {
                                rowLanguages.forEach { language ->
                                    ProfileLanguageCard(
                                        language = language,
                                        itemWidth = itemWidth
                                    )
                                }

                                repeat(3 - rowLanguages.size) {
                                    Spacer(modifier = Modifier.width(itemWidth))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileLanguageCard(
    language: ProfileProgrammingLanguage,
    itemWidth: androidx.compose.ui.unit.Dp
) {
    Column(
        modifier = Modifier
            .width(itemWidth)
            .height(132.dp)
            .clip(MaterialTheme.shapes.large)
            .background(NeutralWhite)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant,
                shape = MaterialTheme.shapes.large
            )
            .padding(horizontal = Spacing.S, vertical = Spacing.S),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.XS)
    ) {
        Image(
            painter = painterResource(id = language.badgeRes),
            contentDescription = "Medalla de ${language.label}",
            modifier = Modifier
                .size(68.dp)
                .clip(MaterialTheme.shapes.medium),
            contentScale = ContentScale.Fit
        )

        Text(
            text = language.label,
            modifier = Modifier.fillMaxWidth(),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.tertiary,
            textAlign = TextAlign.Center,
            maxLines = 3
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 240, name = "Languages Loaded")
@Composable
private fun ProfileLanguagesCardPreview() {
    MentorMindTheme {
        ProfileLanguagesCard(
            languages = listOf(
                ProfileProgrammingLanguage.JAVA,
                ProfileProgrammingLanguage.JAVASCRIPT,
                ProfileProgrammingLanguage.HTML,
                ProfileProgrammingLanguage.CSS
            )
        )
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 220, name = "Without Languages")
@Composable
private fun ProfileLanguagesCardWithoutLanguagesPreview() {
    MentorMindTheme {
        ProfileLanguagesCard(languages = emptyList())
    }
}
