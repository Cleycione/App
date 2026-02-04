package com.petmatch.config

import com.petmatch.dto.ErrorResponse
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.AuthenticationException
import org.springframework.validation.FieldError
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class RestExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(ex: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
        val errorMap = mutableMapOf<String, MutableList<String>>()
        ex.bindingResult.allErrors.forEach {
            val field = (it as? FieldError)?.field ?: "field"
            errorMap.computeIfAbsent(field) { mutableListOf() }.add(it.defaultMessage ?: "Inválido")
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
            ErrorResponse(
                message = "Falha de validação",
                errors = errorMap,
                status = HttpStatus.BAD_REQUEST.value()
            )
        )
    }

    @ExceptionHandler(IllegalArgumentException::class)
    fun handleIllegal(ex: IllegalArgumentException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
            ErrorResponse(
                message = ex.message.orEmpty(),
                errors = emptyMap(),
                status = HttpStatus.BAD_REQUEST.value()
            )
        )

    @ExceptionHandler(NoSuchElementException::class)
    fun handleNotFound(ex: NoSuchElementException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(HttpStatus.NOT_FOUND).body(
            ErrorResponse(
                message = ex.message.orEmpty(),
                errors = emptyMap(),
                status = HttpStatus.NOT_FOUND.value()
            )
        )

    @ExceptionHandler(AuthenticationException::class)
    fun handleAuth(ex: AuthenticationException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
            ErrorResponse(
                message = ex.message ?: "Não autenticado",
                errors = emptyMap(),
                status = HttpStatus.UNAUTHORIZED.value()
            )
        )
}
