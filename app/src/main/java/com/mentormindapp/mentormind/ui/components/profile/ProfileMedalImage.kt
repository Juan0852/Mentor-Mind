package com.mentormindapp.mentormind.ui.components.profile

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileMedal
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@DrawableRes
fun ProfileMedal.medalDrawableRes(): Int = when (this) {
    ProfileMedal.BRONCE -> R.drawable.medal_bronce_seeder
    ProfileMedal.PLATA -> R.drawable.medal_plata_seeder
    ProfileMedal.ORO -> R.drawable.medal_oro_seeder
    ProfileMedal.PLATINO -> R.drawable.medal_platino_seeder
    ProfileMedal.ESMERALDA -> R.drawable.medal_esmeralda_seeder
    ProfileMedal.RUBI -> R.drawable.medal_rubi_seeder
    ProfileMedal.DIAMANTE -> R.drawable.medal_diamante_seeder
}

@Composable
fun ProfileMedalImage(
    medal: ProfileMedal,
    modifier: Modifier = Modifier
) {
    Image(
        painter = painterResource(id = medal.medalDrawableRes()),
        contentDescription = "Medalla ${medal.label}",
        modifier = modifier,
        contentScale = ContentScale.Fit
    )
}

@Preview(showBackground = true, widthDp = 390, heightDp = 210, name = "Profile Medal Assets")
@Composable
private fun ProfileMedalImagePreview() {
    MentorMindTheme {
        Column(
            verticalArrangement = Arrangement.spacedBy(Spacing.M),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfileMedal.entries.chunked(4).forEach { medals ->
                Row(horizontalArrangement = Arrangement.spacedBy(Spacing.S)) {
                    medals.forEach { medal ->
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(Spacing.XS)
                        ) {
                            ProfileMedalImage(
                                medal = medal,
                                modifier = Modifier.size(58.dp)
                            )
                            Text(
                                text = medal.label,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}
