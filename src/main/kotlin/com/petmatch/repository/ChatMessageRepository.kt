package com.petmatch.repository

import com.petmatch.model.ChatMessage
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface ChatMessageRepository : JpaRepository<ChatMessage, UUID> {
    fun findAllByOrderByTimestampDesc(pageable: Pageable): Page<ChatMessage>
}
