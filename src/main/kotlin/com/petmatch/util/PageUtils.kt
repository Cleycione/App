package com.petmatch.util

import com.petmatch.dto.PageResponse
import org.springframework.data.domain.Page

fun <T> Page<T>.toPageResponse(): PageResponse<T> =
    PageResponse(
        content = content,
        totalElements = totalElements,
        totalPages = totalPages,
        size = size,
        number = number
    )

