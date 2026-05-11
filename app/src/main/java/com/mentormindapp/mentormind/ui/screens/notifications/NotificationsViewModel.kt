package com.mentormindapp.mentormind.ui.screens.notifications

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.mentormindapp.mentormind.data.mapper.ui.toNotificationUiModel
import com.mentormindapp.mentormind.domain.model.AppError
import com.mentormindapp.mentormind.domain.model.AppResult
import com.mentormindapp.mentormind.domain.repository.NotificationRepository
import com.mentormindapp.mentormind.ui.screens.notifications.seeders.NotificationsSeeders
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class NotificationsViewModel(
    private val notificationRepository: NotificationRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        NotificationsUiState(
            notifications = NotificationsSeeders.loaded,
            isLoading = true
        )
    )
    val uiState = _uiState.asStateFlow()

    private var isUsingSeederFallback = true

    init {
        loadNotifications()
    }

    fun loadNotifications() {
        viewModelScope.launch {
            _uiState.update { state ->
                state.copy(isLoading = true, error = null)
            }

            when (val result = notificationRepository.getNotifications()) {
                is AppResult.Success -> {
                    isUsingSeederFallback = false
                    _uiState.update {
                        NotificationsUiState(
                            notifications = result.data.map { notification ->
                                notification.toNotificationUiModel()
                            },
                            isLoading = false,
                            error = null
                        )
                    }
                }

                is AppResult.Error -> {
                    isUsingSeederFallback = true
                    _uiState.update { state ->
                        state.copy(
                            isLoading = false,
                            error = result.error.toNotificationsMessage()
                        )
                    }
                }
            }
        }
    }

    fun onMarkAsRead(notificationId: Long) {
        val previousState = _uiState.value
        markNotificationLocally(notificationId)

        if (isUsingSeederFallback) return

        viewModelScope.launch {
            when (val result = notificationRepository.markNotificationRead(notificationId)) {
                is AppResult.Success -> {
                    val updatedNotification = result.data.toNotificationUiModel()
                    _uiState.update { state ->
                        state.copy(
                            notifications = state.notifications.map { notification ->
                                if (notification.id == notificationId) updatedNotification else notification
                            },
                            error = null
                        )
                    }
                }

                is AppResult.Error -> {
                    _uiState.value = previousState.copy(error = result.error.toNotificationsMessage())
                }
            }
        }
    }

    fun onNotificationClicked(notificationId: Long) {
        onMarkAsRead(notificationId)
    }

    private fun markNotificationLocally(notificationId: Long) {
        _uiState.update { state ->
            state.copy(
                notifications = state.notifications.map { notification ->
                    if (notification.id == notificationId) {
                        notification.copy(isRead = true)
                    } else {
                        notification
                    }
                }
            )
        }
    }

    fun onMarkAllAsRead() {
        val previousState = _uiState.value
        _uiState.update { state ->
            state.copy(
                notifications = state.notifications.map { it.copy(isRead = true) }
            )
        }

        if (isUsingSeederFallback) return

        viewModelScope.launch {
            when (val result = notificationRepository.markAllNotificationsRead()) {
                is AppResult.Success -> {
                    _uiState.update { state ->
                        state.copy(
                            notifications = result.data.map { notification ->
                                notification.toNotificationUiModel()
                            },
                            error = null
                        )
                    }
                }

                is AppResult.Error -> {
                    _uiState.value = previousState.copy(error = result.error.toNotificationsMessage())
                }
            }
        }
    }

    private fun AppError.toNotificationsMessage(): String {
        return when (this) {
            AppError.Network -> "No se pudo conectar con el servidor."
            AppError.Unauthorized -> "Tu sesión expiró. Inicia sesión de nuevo."
            AppError.EmptyBody -> "El servidor no devolvió notificaciones."
            is AppError.Validation -> message ?: "No se pudo procesar la notificación."
            is AppError.Server -> message ?: "Error del servidor al cargar notificaciones."
            is AppError.Unknown -> message ?: "No se pudieron cargar las notificaciones."
        }
    }

    companion object {
        fun factory(notificationRepository: NotificationRepository): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return NotificationsViewModel(notificationRepository) as T
                }
            }
        }
    }
}
