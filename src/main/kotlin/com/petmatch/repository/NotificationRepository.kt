package com.petmatch.repository

import com.petmatch.model.Notification
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface NotificationRepository : JpaRepository<Notification, UUID> {
    fun countByUserIdAndReadFalse(userId: UUID): Long
    fun findByUserIdOrderByTimeDesc(userId: UUID): List<Notification>
    fun findByUserIdOrderByTimeDesc(userId: UUID, pageable: Pageable): Page<Notification>
}
