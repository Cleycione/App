package com.petmatch.repository

import com.petmatch.model.User
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional
import java.util.UUID

interface UserRepository : JpaRepository<User, UUID> {
    fun findByEmail(email: String): Optional<User>
    fun findByPhone(phone: String): Optional<User>
    fun findByNameIgnoreCase(name: String): Optional<User>
    fun existsByEmail(email: String): Boolean
    fun existsByPhone(phone: String): Boolean
    fun existsByCpf(cpf: String): Boolean
}
