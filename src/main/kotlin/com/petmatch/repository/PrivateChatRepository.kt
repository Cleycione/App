package com.petmatch.repository

import com.petmatch.model.PrivateChat
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import java.util.UUID

interface PrivateChatRepository : JpaRepository<PrivateChat, UUID> {
    @Query(
        "select c from PrivateChat c join c.participants p where p.id = :userId"
    )
    fun findByParticipant(@Param("userId") userId: UUID, pageable: Pageable): Page<PrivateChat>
}

