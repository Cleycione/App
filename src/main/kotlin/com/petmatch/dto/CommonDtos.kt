package com.petmatch.dto

data class OkResponse(
    val ok: Boolean = true
)

data class IdResponse(
    val id: String
)

data class PageResponse<T>(
    val content: List<T>,
    val totalElements: Long,
    val totalPages: Int,
    val size: Int,
    val number: Int
)

data class ErrorResponse(
    val message: String,
    val errors: Map<String, List<String>>,
    val status: Int
)
