package com.mentormindapp.mentormind.ui.screens.publish

sealed interface PublishUiEvent {
    data object NavigateAfterPublish : PublishUiEvent
}
