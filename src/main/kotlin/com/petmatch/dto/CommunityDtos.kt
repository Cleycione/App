package com.petmatch.dto

import jakarta.validation.constraints.NotBlank

data class ChatMessageRequest(
    @field:NotBlank val message: String,
    val mentions: List<String> = emptyList(),
    val imageUrl: String? = null,
    val isPinned: Boolean = false
)

data class ChatMessageResponse(
    val id: String,
    val userId: String,
    val userName: String,
    val userAvatar: String?,
    val message: String,
    val timestamp: String,
    val mentions: List<String>,
    val imageUrl: String?,
    val isPinned: Boolean
)

data class MentionResponse(
    val id: String,
    val messageId: String,
    val messagePreview: String,
    val timestamp: String,
    val read: Boolean
)
