package com.mentormindapp.mentormind.ui.screens.messages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.ui.screens.messages.seeders.MessagesSeeders

@Composable
fun MessagesRoute(
    courseId: String,
    onBackClick: () -> Unit = {}
) {
    var draftMessage by rememberSaveable(courseId) { mutableStateOf("") }
    var messages by remember(courseId) {
        mutableStateOf(MessagesSeeders.sampleMessages(courseId))
    }
    var hiddenMessageIds by remember(courseId) { mutableStateOf(emptySet<String>()) }
    var pinnedMessageIds by remember(courseId) { mutableStateOf(emptySet<String>()) }

    val currentUserId = "compose-3"

    MessagesScreen(
        uiState = MessagesUiState(
            courseId = courseId,
            courseTitle = MessagesSeeders.courseTitle(courseId),
            participantsLabel = MessagesSeeders.participantsLabel(courseId),
            messages = messages.filterNot { message -> hiddenMessageIds.contains(message.id) },
            pinnedMessageIds = pinnedMessageIds
        ),
        currentUserId = currentUserId,
        draftMessage = draftMessage,
        onDraftMessageChanged = { draftMessage = it },
        onSendClick = {
            val cleanMessage = draftMessage.trim()

            if (cleanMessage.isNotEmpty()) {
                messages = messages + CourseMessageUiModel(
                    id = "local-${System.currentTimeMillis()}",
                    authorName = "Tu",
                    body = cleanMessage,
                    timeLabel = "Ahora",
                    avatarRes = R.drawable.image_product,
                    isMine = true
                )
                draftMessage = ""
            }
        },
        onTogglePinMessage = { messageId ->
            pinnedMessageIds = if (pinnedMessageIds.contains(messageId)) {
                pinnedMessageIds - messageId
            } else {
                pinnedMessageIds + messageId
            }
        },
        onDeleteMessageForMe = { messageId ->
            hiddenMessageIds = hiddenMessageIds + messageId
        },
        onDeleteMessageForEveryone = { messageId ->
            messages = messages.filterNot { message -> message.id == messageId }
            pinnedMessageIds = pinnedMessageIds - messageId
            hiddenMessageIds = hiddenMessageIds - messageId
        },
        onBackClick = onBackClick
    )
}