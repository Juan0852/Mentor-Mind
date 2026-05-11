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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PushPin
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
import androidx.compose.runtime.LaunchedEffect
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
    currentUserId: String,
    draftMessage: String,
    onDraftMessageChanged: (String) -> Unit,
    onSendClick: () -> Unit,
    onTogglePinMessage: (String) -> Unit,
    onDeleteMessageForMe: (String) -> Unit,
    onDeleteMessageForEveryone: (String) -> Unit,
    onBackClick: () -> Unit = {}
) {
    val listState = rememberLazyListState()

    LaunchedEffect(uiState.messages.size) {
        if (uiState.messages.isNotEmpty()) {
            listState.animateScrollToItem(uiState.messages.size - 1)
        }
    }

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

            if (uiState.error != null) {
                MessageErrorBanner(error = uiState.error)
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                if (uiState.isLoading && uiState.messages.isEmpty()) {
                    MessagesLoadingState()
                } else if (uiState.messages.isEmpty()) {
                    MessagesEmptyState()
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        state = listState,
                        contentPadding = PaddingValues(Spacing.M),
                        verticalArrangement = Arrangement.spacedBy(Spacing.S)
                    ) {
                        val pinnedMessages = uiState.pinnedMessages
                        val unpinnedMessages = uiState.unpinnedMessages

                        if (pinnedMessages.isNotEmpty()) {
                            item {
                                PinnedSectionHeader()
                            }

                            items(
                                items = pinnedMessages,
                                key = { it.id }
                            ) { message ->
                                MessageBubble(
                                    message = message,
                                    isPinned = true,
                                    currentUserId = currentUserId,
                                    onTogglePinMessage = { onTogglePinMessage(message.id) },
                                    onDeleteMessageForMe = { onDeleteMessageForMe(message.id) },
                                    onDeleteMessageForEveryone = { onDeleteMessageForEveryone(message.id) }
                                )
                            }

                            item {
                                Spacer(Modifier.height(Spacing.M))
                            }
                        }

                        items(
                            items = unpinnedMessages,
                            key = { it.id }
                        ) { message ->
                            MessageBubble(
                                message = message,
                                isPinned = uiState.pinnedMessageIds.contains(message.id),
                                currentUserId = currentUserId,
                                onTogglePinMessage = { onTogglePinMessage(message.id) },
                                onDeleteMessageForMe = { onDeleteMessageForMe(message.id) },
                                onDeleteMessageForEveryone = { onDeleteMessageForEveryone(message.id) }
                            )
                        }
                    }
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
private fun MessageErrorBanner(error: String) {
    Text(
        text = error,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Spacing.M, vertical = Spacing.XXS),
        style = MaterialTheme.typography.labelSmall,
        color = MaterialTheme.colorScheme.error
    )
}

@Composable
private fun MessagesLoadingState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Cargando mensajes...",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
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
            .padding(horizontal = Spacing.M, vertical = Spacing.XS),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = courseTitle,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onSurface,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = participantsLabel,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun PinnedSectionHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = Spacing.XXS),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Icon(
            imageVector = Icons.Default.PushPin,
            contentDescription = null,
            modifier = Modifier.size(14.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(Modifier.width(Spacing.XXS))

        Text(
            text = "Mensajes fijados",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun MessagesEmptyState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Sin mensajes",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(Modifier.height(Spacing.XXS))

            Text(
                text = "Se el primero en enviar un mensaje.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun MessageBubble(
    message: CourseMessageUiModel,
    isPinned: Boolean,
    currentUserId: String,
    onTogglePinMessage: () -> Unit,
    onDeleteMessageForMe: () -> Unit,
    onDeleteMessageForEveryone: () -> Unit
) {
    var isMenuExpanded by remember { mutableStateOf(false) }

    val bubbleColor = when {
        isPinned -> MaterialTheme.colorScheme.primaryContainer
        message.isMine -> MaterialTheme.colorScheme.secondaryContainer
        message.isAuthorTeacher -> MaterialTheme.colorScheme.tertiary.copy(alpha = 0.12f)
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val bubbleContentColor = when {
        isPinned -> MaterialTheme.colorScheme.onPrimaryContainer
        else -> MaterialTheme.colorScheme.onSurface
    }
    val showDeleteForEveryone = message.isAuthorTeacher || message.isMine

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
                .padding(horizontal = Spacing.M, vertical = Spacing.S)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (!message.isMine) {
                    MessageAvatar(message = message)

                    Spacer(Modifier.width(Spacing.XS))
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = message.authorName,
                            style = MaterialTheme.typography.labelMedium,
                            color = bubbleContentColor,
                            fontWeight = FontWeight.Bold
                        )

                        if (message.isAuthorTeacher) {
                            Spacer(Modifier.width(Spacing.XXS))

                            Text(
                                text = "Profesor",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.tertiary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = message.timeLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        if (isPinned) {
                            Spacer(Modifier.width(Spacing.XXS))

                            Icon(
                                imageVector = Icons.Default.PushPin,
                                contentDescription = "Fijado",
                                modifier = Modifier.size(12.dp),
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }

                Box {
                    IconButton(
                        onClick = { isMenuExpanded = true },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Opciones del mensaje",
                            modifier = Modifier.size(18.dp),
                            tint = bubbleContentColor.copy(alpha = 0.6f)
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
                        if (showDeleteForEveryone) {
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
            }

            Spacer(Modifier.height(Spacing.XXS))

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
            .size(32.dp)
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
            .padding(horizontal = Spacing.M, vertical = Spacing.S),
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
            shape = MaterialTheme.shapes.large,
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
        MessagesScreen(
            uiState = MessagesUiState(
                courseId = "android-compose",
                courseTitle = MessagesSeeders.courseTitle("android-compose"),
                participantsLabel = MessagesSeeders.participantsLabel("android-compose"),
                messages = MessagesSeeders.sampleMessages("android-compose")
            ),
            currentUserId = "compose-3",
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

@Preview(showBackground = true)
@Composable
private fun MessagesEmptyPreview() {
    MentorMindTheme {
        MessagesScreen(
            uiState = MessagesUiState(
                courseId = "empty-course",
                courseTitle = "Curso vacio",
                participantsLabel = "0 participantes",
                messages = emptyList()
            ),
            currentUserId = "user-1",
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
