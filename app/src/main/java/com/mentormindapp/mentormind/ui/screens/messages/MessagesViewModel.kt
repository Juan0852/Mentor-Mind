package com.mentormindapp.mentormind.ui.screens.messages

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.data.mapper.ui.toCourseMessageUiModel
import com.mentormindapp.mentormind.domain.model.AppError
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.CourseRoom
import com.mentormindapp.mentormind.domain.model.Message
import com.mentormindapp.mentormind.domain.repository.MessageDeleteScope
import com.mentormindapp.mentormind.domain.repository.MessageRepository
import com.mentormindapp.mentormind.ui.screens.messages.seeders.MessagesSeeders
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MessagesViewModel(
    private val courseId: String,
    private val messageRepository: MessageRepository
) : ViewModel() {

    private val remoteCourseId = courseId.toLongOrNull()

    private val _uiState = MutableStateFlow(
        MessagesUiState(
            courseId = courseId,
            courseTitle = MessagesSeeders.courseTitle(courseId),
            participantsLabel = MessagesSeeders.participantsLabel(courseId),
            messages = MessagesSeeders.sampleMessages(courseId),
            isLoading = remoteCourseId != null
        )
    )
    val uiState = _uiState.asStateFlow()

    private val _draftMessage = MutableStateFlow("")
    val draftMessage = _draftMessage.asStateFlow()

    init {
        loadMessages()
    }

    fun loadMessages() {
        val courseId = remoteCourseId ?: return

        viewModelScope.launch {
            _uiState.update { state ->
                state.copy(isLoading = true, error = null)
            }

            when (val result = messageRepository.getCourseRoom(courseId)) {
                is AppResult.Success -> {
                    _uiState.update { result.data.toUiState() }
                }

                is AppResult.Error -> {
                    _uiState.update { state ->
                        state.copy(
                            isLoading = false,
                            error = result.error.toMessagesMessage()
                        )
                    }
                }
            }
        }
    }

    fun onDraftMessageChanged(message: String) {
        _draftMessage.value = message
    }

    fun onSendClicked() {
        val cleanMessage = _draftMessage.value.trim()
        if (cleanMessage.isEmpty()) return

        if (isUsingLocalFallback()) {
            addLocalMessage(cleanMessage)
            _draftMessage.value = ""
            return
        }

        val courseId = remoteCourseId ?: return
        viewModelScope.launch {
            when (val result = messageRepository.sendMessage(courseId, cleanMessage)) {
                is AppResult.Success -> {
                    _uiState.update { state ->
                        state.copy(
                            messages = state.messages + result.data.toCourseMessageUiModel(),
                            error = null
                        )
                    }
                    _draftMessage.value = ""
                }

                is AppResult.Error -> {
                    _uiState.update { state ->
                        state.copy(error = result.error.toMessagesMessage())
                    }
                }
            }
        }
    }

    fun onTogglePinMessage(messageId: String) {
        val shouldPin = !_uiState.value.pinnedMessageIds.contains(messageId)

        if (isUsingLocalFallback() || messageId.toLongOrNull() == null) {
            updatePinLocally(messageId, shouldPin)
            return
        }

        val previousState = _uiState.value
        updatePinLocally(messageId, shouldPin)

        viewModelScope.launch {
            when (val result = messageRepository.pinMessage(remoteCourseId ?: return@launch, messageId.toLong(), shouldPin)) {
                is AppResult.Success -> {
                    replaceMessage(result.data)
                }

                is AppResult.Error -> {
                    _uiState.value = previousState.copy(error = result.error.toMessagesMessage())
                }
            }
        }
    }

    fun onDeleteMessageForMe(messageId: String) {
        deleteMessage(messageId, MessageDeleteScope.FOR_ME)
    }

    fun onDeleteMessageForEveryone(messageId: String) {
        deleteMessage(messageId, MessageDeleteScope.FOR_EVERYONE)
    }

    private fun deleteMessage(messageId: String, scope: MessageDeleteScope) {
        if (isUsingLocalFallback() || messageId.toLongOrNull() == null) {
            removeMessageLocally(messageId)
            return
        }

        val previousState = _uiState.value
        removeMessageLocally(messageId)

        viewModelScope.launch {
            when (val result = messageRepository.deleteMessage(remoteCourseId ?: return@launch, messageId.toLong(), scope)) {
                is AppResult.Success -> Unit
                is AppResult.Error -> {
                    _uiState.value = previousState.copy(error = result.error.toMessagesMessage())
                }
            }
        }
    }

    private fun addLocalMessage(body: String) {
        _uiState.update { state ->
            state.copy(
                messages = state.messages + CourseMessageUiModel(
                    id = "local-${System.currentTimeMillis()}",
                    authorName = "Tu",
                    body = body,
                    timeLabel = "Ahora",
                    avatarRes = R.drawable.image_product,
                    isMine = true
                )
            )
        }
    }

    private fun updatePinLocally(messageId: String, shouldPin: Boolean) {
        _uiState.update { state ->
            val pinnedMessageIds = if (shouldPin) {
                state.pinnedMessageIds + messageId
            } else {
                state.pinnedMessageIds - messageId
            }
            state.copy(pinnedMessageIds = pinnedMessageIds)
        }
    }

    private fun removeMessageLocally(messageId: String) {
        _uiState.update { state ->
            state.copy(
                messages = state.messages.filterNot { message -> message.id == messageId },
                pinnedMessageIds = state.pinnedMessageIds - messageId
            )
        }
    }

    private fun replaceMessage(message: Message) {
        val uiMessage = message.toCourseMessageUiModel()
        _uiState.update { state ->
            val messages = state.messages.map { currentMessage ->
                if (currentMessage.id == uiMessage.id) uiMessage else currentMessage
            }
            val pinnedMessageIds = if (message.isPinned) {
                state.pinnedMessageIds + uiMessage.id
            } else {
                state.pinnedMessageIds - uiMessage.id
            }
            state.copy(
                messages = messages,
                pinnedMessageIds = pinnedMessageIds,
                error = null
            )
        }
    }

    private fun isUsingLocalFallback(): Boolean {
        return remoteCourseId == null || _uiState.value.error != null
    }

    private fun CourseRoom.toUiState(): MessagesUiState {
        val allMessages = (messages + pinnedMessages)
            .distinctBy { message -> message.id }
            .sortedBy { message -> message.createdAt }
        return MessagesUiState(
            courseId = courseId.toString(),
            courseTitle = title,
            participantsLabel = "$participantsCount estudiantes y 1 profesor",
            messages = allMessages.map { message -> message.toCourseMessageUiModel() },
            pinnedMessageIds = allMessages
                .filter { message -> message.isPinned }
                .map { message -> message.id.toString() }
                .toSet(),
            isLoading = false,
            error = null
        )
    }

    private fun AppError.toMessagesMessage(): String {
        return when (this) {
            AppError.Network -> "No se pudo conectar con el servidor."
            AppError.Unauthorized -> "Tu sesión expiró. Inicia sesión de nuevo."
            AppError.EmptyBody -> "El servidor no devolvió mensajes."
            is AppError.Validation -> message ?: "No se pudo procesar la sala."
            is AppError.Server -> message ?: "Error del servidor al actualizar mensajes."
            is AppError.Unknown -> message ?: "No se pudieron cargar los mensajes."
        }
    }

    companion object {
        fun factory(
            courseId: String,
            messageRepository: MessageRepository
        ): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return MessagesViewModel(courseId, messageRepository) as T
                }
            }
        }
    }
}
