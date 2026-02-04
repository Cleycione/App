package com.petmatch.repository

import com.petmatch.model.UserMention
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import java.util.UUID

interface UserMentionRepository : JpaRepository<UserMention, UUID> {
    fun findByUserId(userId: UUID, pageable: Pageable): Page<UserMention>
    fun findByUserIdAndReadFalse(userId: UUID): List<UserMention>
}
