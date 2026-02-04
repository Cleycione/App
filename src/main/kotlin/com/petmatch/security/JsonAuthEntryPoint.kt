package com.petmatch.security

import com.fasterxml.jackson.databind.ObjectMapper
import com.petmatch.dto.ErrorResponse
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.http.HttpStatus
import org.springframework.security.core.AuthenticationException
import org.springframework.security.web.AuthenticationEntryPoint
import org.springframework.stereotype.Component

@Component
class JsonAuthEntryPoint(
    private val objectMapper: ObjectMapper
) : AuthenticationEntryPoint {
    override fun commence(
        request: HttpServletRequest,
        response: HttpServletResponse,
        authException: AuthenticationException
    ) {
        response.status = HttpStatus.UNAUTHORIZED.value()
        response.contentType = "application/json"
        val body = ErrorResponse(
            message = "Não autenticado",
            errors = emptyMap(),
            status = HttpStatus.UNAUTHORIZED.value()
        )
        response.writer.write(objectMapper.writeValueAsString(body))
    }
}

