package com.mentormindapp.mentormind.domain.model

import com.mentormindapp.mentormind.ui.components.TabType

data class FilterTab(
    val id: String,
    val type: TabType,
    val label: String = type.displayName
)