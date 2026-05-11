package com.mentormindapp.mentormind.ui.screens.messages

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mentormindapp.mentormind.R
import com.mentormindapp.mentormind.data.mapper.ui.toCourseMessageUiModel
import com.mentormindapp.mentormind.domain.model.AppError
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.model.Message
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

            when (val result = messageRepository.getCourseMessages(courseId)) {
                is AppResult.Success -> {
                    _uiState.update { state ->
                        state.copy(
                            isLoading = false,
                            messages = result.data.map { it.toCourseMessageUiModel() }
                        )
                    }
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

    fun onDraftMessageChanged(text: String) {
        _draftMessage.value = text
    }

    fun onSendMessage() {
        val courseId = remoteCourseId ?: return
        val text = _draftMessage.value.trim()
        if (text.isBlank()) return

        _draftMessage.value = ""

        viewModelScope.launch {
            when (messageRepository.sendMessage(courseId, text)) {
                is AppResult.Success -> loadMessages()
                is AppResult.Error -> {}
            }
        }
    }

    fun onPinMessage(messageId: Long) {
        val courseId = remoteCourseId ?: return

        viewModelScope.launch {
            when (messageRepository.pinMessage(courseId, messageId)) {
                is AppResult.Success -> loadMessages()
                is AppResult.Error -> {}
            }
        }
    }

    fun onDeleteMessage(messageId: Long) {
        val courseId = remoteCourseId ?: return

        viewModelScope.launch {
            when (messageRepository.deleteMessage(courseId, messageId)) {
                is AppResult.Success -> loadMessages()
                is AppResult.Error -> {}
            }
        }
    }

    private fun AppError.toMessagesMessage(): String {
        return when (this) {
            AppError.Network -> "No se pudo conectar con el servidor."
            AppError.Unauthorized -> "Sesion expirada."
            else -> "Error al cargar los mensajes."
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
