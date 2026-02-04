package com.petmatch.dto

data class NotificationResponse(
    val id: String,
    val type: String,
    val title: String,
    val message: String,
    val time: String,
    val read: Boolean,
    val imageUrl: String?,
    val priority: String
)

data class NotificationCountResponse(
    val count: Long
)
