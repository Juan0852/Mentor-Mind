package com.mentormindapp.mentormind.ui.components.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.mentormindapp.mentormind.ui.screens.profile.ProfileFriendUi
import com.mentormindapp.mentormind.ui.screens.profile.ProfileUi
import com.mentormindapp.mentormind.ui.screens.profile.enums.ProfileRole
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.NeutralWhite
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun ProfilePublicDialog(
    friend: ProfileFriendUi,
    publicProfile: ProfileUi? = null,
    isLoading: Boolean = false,
    errorMessage: String? = null,
    onDismissRequest: () -> Unit
) {
    val displayName = publicProfile?.username ?: friend.username
    val displayRole = publicProfile?.role ?: friend.role
    val displayInitials = publicProfile?.initials ?: friend.initials

    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(Spacing.M),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(0.75f),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = NeutralWhite)
            ) {
                Box(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(Spacing.L),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(Spacing.M)
                    ) {
                        Spacer(modifier = Modifier.weight(1f, fill = false))

                        Box(
                            modifier = Modifier
                                .size(96.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer)
                                .border(
                                    width = 2.dp,
                                    color = MaterialTheme.colorScheme.primary,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = displayInitials,
                                style = MaterialTheme.typography.headlineLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }

                        Text(
                            text = displayName,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Row(
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            val roleBadgeColor = when (displayRole) {
                                ProfileRole.TEACHER -> MaterialTheme.colorScheme.secondary
                                ProfileRole.STUDENT -> MaterialTheme.colorScheme.tertiary
                            }

                            Box(
                                modifier = Modifier
                                    .clip(MaterialTheme.shapes.small)
                                    .background(roleBadgeColor.copy(alpha = 0.18f))
                                    .padding(horizontal = Spacing.S, vertical = Spacing.XXS)
                            ) {
                                Text(
                                    text = displayRole.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = roleBadgeColor
                                )
                            }
                        }

                        PublicProfileDetails(
                            publicProfile = publicProfile,
                            isLoading = isLoading,
                            errorMessage = errorMessage
                        )

                        Spacer(modifier = Modifier.weight(1f, fill = false))
                    }

                    IconButton(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(Spacing.S)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surface),
                        onClick = onDismissRequest
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Cerrar perfil",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PublicProfileDetails(
    publicProfile: ProfileUi?,
    isLoading: Boolean,
    errorMessage: String?
) {
    when {
        isLoading -> {
            Text(
                text = "Cargando perfil...",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        errorMessage != null -> {
            Text(
                text = errorMessage,
                modifier = Modifier.widthIn(max = 280.dp),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }

        publicProfile != null -> {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(Spacing.S)
            ) {
                if (!publicProfile.description.isNullOrBlank()) {
                    Text(
                        text = publicProfile.description,
                        modifier = Modifier.widthIn(max = 280.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(Spacing.M),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PublicProfileStat(label = "Amigos", value = publicProfile.friendsCount.toString())
                    PublicProfileStat(label = "Stars", value = publicProfile.starsReceived.toString())
                    PublicProfileStat(label = "Posts", value = publicProfile.posts.size.toString())
                }

                if (publicProfile.languages.isNotEmpty()) {
                    Text(
                        text = publicProfile.languages.joinToString(separator = " · ") { it.label },
                        modifier = Modifier.widthIn(max = 280.dp),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        else -> {
            Text(
                text = "Más información próximamente",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun PublicProfileStat(
    label: String,
    value: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ProfilePublicDialogPreview() {
    MentorMindTheme {
        ProfilePublicDialog(
            friend = ProfileFriendUi(
                id = 2,
                username = "Carlos Dev",
                role = ProfileRole.TEACHER
            ),
            onDismissRequest = {}
        )
    }
}
