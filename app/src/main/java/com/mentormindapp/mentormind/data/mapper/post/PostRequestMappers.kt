package com.mentormindapp.mentormind.data.mapper.post

import com.mentormindapp.mentormind.domain.model.PostCategory

fun PostCategory.toRemoteValue(): String {
    return when (this) {
        PostCategory.GENERAL -> "GENERAL"
        PostCategory.ACHIEVEMENT -> "ACHIEVEMENT"
        PostCategory.QUESTION -> "QUESTION"
        PostCategory.PROJECT -> "PROJECT"
        PostCategory.RESOURCE -> "RESOURCE"
    }
}
