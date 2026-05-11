package com.mentormindapp.mentormind.ui.screens.messages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mentormindapp.mentormind.domain.repository.MessageRepository

@Composable
fun MessagesRoute(
    courseId: String,
    messageRepository: MessageRepository,
    onBackClick: () -> Unit = {}
) {
    val viewModel: MessagesViewModel = viewModel(
        factory = MessagesViewModel.factory(
            courseId = courseId,
            messageRepository = messageRepository
        )
    )
    val uiState by viewModel.uiState.collectAsState()
    val draftMessage by viewModel.draftMessage.collectAsState()
    val currentUserId = "compose-3"

    MessagesScreen(
        uiState = uiState,
        currentUserId = currentUserId,
        draftMessage = draftMessage,
        onDraftMessageChanged = viewModel::onDraftMessageChanged,
        onSendClick = viewModel::onSendClicked,
        onTogglePinMessage = viewModel::onTogglePinMessage,
        onDeleteMessageForMe = viewModel::onDeleteMessageForMe,
        onDeleteMessageForEveryone = viewModel::onDeleteMessageForEveryone,
        onBackClick = onBackClick
    )
}
