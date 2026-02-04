package com.petmatch.repository

import com.petmatch.model.PrivateChatMessage
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface PrivateChatMessageRepository : JpaRepository<PrivateChatMessage, UUID> {
    fun findByChatIdOrderByCreatedAtAsc(chatId: UUID, pageable: Pageable): Page<PrivateChatMessage>
}

