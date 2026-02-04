package com.petmatch.repository

import com.petmatch.model.UserPreferences
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface UserPreferencesRepository : JpaRepository<UserPreferences, UUID> {
    fun findByUserId(userId: UUID): UserPreferences?
}
