package com.petmatch.security

import com.fasterxml.jackson.databind.ObjectMapper
import com.petmatch.dto.ErrorResponse
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.http.HttpStatus
import org.springframework.security.access.AccessDeniedException
import org.springframework.security.web.access.AccessDeniedHandler
import org.springframework.stereotype.Component

@Component
class JsonAccessDeniedHandler(
    private val objectMapper: ObjectMapper
) : AccessDeniedHandler {
    override fun handle(
        request: HttpServletRequest,
        response: HttpServletResponse,
        accessDeniedException: AccessDeniedException
    ) {
        response.status = HttpStatus.FORBIDDEN.value()
        response.contentType = "application/json"
        val body = ErrorResponse(
            message = "Acesso negado",
            errors = emptyMap(),
            status = HttpStatus.FORBIDDEN.value()
        )
        response.writer.write(objectMapper.writeValueAsString(body))
    }
}

