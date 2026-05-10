package com.mentormindapp.mentormind.ui.screens.messages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mentormindapp.mentormind.ui.components.topBar.AppTopBar
import com.mentormindapp.mentormind.ui.screens.messages.seeders.MessagesSeeders
import com.mentormindapp.mentormind.ui.theme.MentorMindTheme
import com.mentormindapp.mentormind.ui.theme.Spacing

@Composable
fun MessagesScreen(
    uiState: MessagesUiState,
    draftMessage: String,
    onDraftMessageChanged: (String) -> Unit,
    onSendClick: () -> Unit,
    onTogglePinMessage: (String) -> Unit,
    onDeleteMessageForMe: (String) -> Unit,
    onDeleteMessageForEveryone: (String) -> Unit,
    onBackClick: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            AppTopBar(
                title = "Mensajes",
                showBackButton = true,
                onBackClicked = onBackClick
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            MessagesHeader(
                courseTitle = uiState.courseTitle,
                participantsLabel = uiState.participantsLabel
            )

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(Spacing.M),
                verticalArrangement = Arrangement.spacedBy(Spacing.S)
            ) {
                items(
                    items = uiState.messages.sortedByDescending { message ->
                        uiState.pinnedMessageIds.contains(message.id)
                    },
                    key = { message -> message.id }
                ) { message ->
                    MessageBubble(
                        message = message,
                        isPinned = uiState.pinnedMessageIds.contains(message.id),
                        onTogglePinMessage = { onTogglePinMessage(message.id) },
                        onDeleteMessageForMe = { onDeleteMessageForMe(message.id) },
                        onDeleteMessageForEveryone = { onDeleteMessageForEveryone(message.id) }
                    )
                }
            }

            MessageInput(
                draftMessage = draftMessage,
                onDraftMessageChanged = onDraftMessageChanged,
                onSendClick = onSendClick,
                modifier = Modifier.imePadding()
            )
        }
    }
}

@Composable
private fun MessagesHeader(
    courseTitle: String,
    participantsLabel: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(Spacing.M),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(MaterialTheme.shapes.medium)
                .background(MaterialTheme.colorScheme.secondary)
                .padding(horizontal = Spacing.M, vertical = Spacing.M),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = courseTitle,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSecondary,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(4.dp))

            Text(
                text = participantsLabel,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSecondary
            )
        }
    }
}

@Composable
private fun MessageBubble(
    message: CourseMessageUiModel,
    isPinned: Boolean,
    onTogglePinMessage: () -> Unit,
    onDeleteMessageForMe: () -> Unit,
    onDeleteMessageForEveryone: () -> Unit
) {
    var isMenuExpanded by remember { mutableStateOf(false) }
    val bubbleColor = when {
        isPinned -> MaterialTheme.colorScheme.primaryContainer
        message.isMine -> MaterialTheme.colorScheme.secondaryContainer
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val bubbleContentColor = if (isPinned) {
        MaterialTheme.colorScheme.onPrimaryContainer
    } else {
        MaterialTheme.colorScheme.onSurface
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isMine) Arrangement.End else Arrangement.Start,
        verticalAlignment = Alignment.Top
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 300.dp)
                .clip(MaterialTheme.shapes.medium)
                .background(bubbleColor)
                .padding(horizontal = 12.dp, vertical = 10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                MessageAvatar(message = message)

                Spacer(Modifier.width(Spacing.S))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = message.authorName,
                        style = MaterialTheme.typography.labelMedium,
                        color = bubbleContentColor,
                        fontWeight = FontWeight.Bold
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = message.timeLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        if (isPinned) {
                            Spacer(Modifier.width(8.dp))

                            Text(
                                text = "Fijado",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Box {
                    IconButton(onClick = { isMenuExpanded = true }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Opciones del mensaje",
                            tint = bubbleContentColor
                        )
                    }

                    DropdownMenu(
                        expanded = isMenuExpanded,
                        onDismissRequest = { isMenuExpanded = false }
                    ) {
                        DropdownMenuItem(
                            text = {
                                Text(text = if (isPinned) "Desfijar mensaje" else "Fijar mensaje")
                            },
                            onClick = {
                                isMenuExpanded = false
                                onTogglePinMessage()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text(text = "Eliminar para mi") },
                            onClick = {
                                isMenuExpanded = false
                                onDeleteMessageForMe()
                            }
                        )
                        DropdownMenuItem(
                            text = { Text(text = "Eliminar para todos") },
                            onClick = {
                                isMenuExpanded = false
                                onDeleteMessageForEveryone()
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            Text(
                text = message.body,
                modifier = Modifier.fillMaxWidth(),
                style = MaterialTheme.typography.bodyMedium,
                color = bubbleContentColor
            )
        }
    }
}

@Composable
private fun MessageAvatar(
    message: CourseMessageUiModel
) {
    Image(
        painter = painterResource(id = message.avatarRes),
        contentDescription = "Foto de ${message.authorName}",
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentScale = ContentScale.Crop
    )
}

@Composable
private fun MessageInput(
    draftMessage: String,
    onDraftMessageChanged: (String) -> Unit,
    onSendClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(Spacing.M),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = draftMessage,
            onValueChange = onDraftMessageChanged,
            modifier = Modifier.weight(1f),
            placeholder = {
                Text(text = "Escribe un mensaje")
            },
            maxLines = 3,
            shape = MaterialTheme.shapes.medium,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.18f),
                unfocusedContainerColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.12f),
                disabledContainerColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.08f),
                focusedIndicatorColor = MaterialTheme.colorScheme.tertiary,
                unfocusedIndicatorColor = MaterialTheme.colorScheme.tertiary.copy(alpha = 0.62f)
            )
        )

        Spacer(Modifier.width(Spacing.XXS))

        IconButton(
            enabled = draftMessage.isNotBlank(),
            onClick = onSendClick
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.Send,
                contentDescription = "Enviar mensaje",
                modifier = Modifier.size(20.dp),
                tint = if (draftMessage.isNotBlank()) {
                    MaterialTheme.colorScheme.secondary
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MessagesScreenPreview() {
    MentorMindTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            MessagesScreen(
                uiState = MessagesUiState(
                    courseId = "android-compose",
                    courseTitle = MessagesSeeders.courseTitle("android-compose"),
                    participantsLabel = MessagesSeeders.participantsLabel("android-compose"),
                    messages = MessagesSeeders.sampleMessages("android-compose")
                ),
                draftMessage = "",
                onDraftMessageChanged = {},
                onSendClick = {},
                onTogglePinMessage = {},
                onDeleteMessageForMe = {},
                onDeleteMessageForEveryone = {},
                onBackClick = {}
            )
        }
    }
}
