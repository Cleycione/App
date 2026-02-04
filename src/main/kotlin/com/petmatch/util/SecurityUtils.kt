package com.petmatch.util

import com.petmatch.security.UserPrincipal
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException
import java.util.UUID

object SecurityUtils {
    fun currentUserId(): UUID {
        val auth = SecurityContextHolder.getContext().authentication
            ?: throw AuthenticationCredentialsNotFoundException("Usuário não autenticado")
        val principal = auth.principal as? UserPrincipal
            ?: throw AuthenticationCredentialsNotFoundException("Usuário não autenticado")
        return principal.id
    }
}
