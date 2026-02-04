package com.petmatch.repository

import com.petmatch.model.OwnerClaim
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface OwnerClaimRepository : JpaRepository<OwnerClaim, UUID> {
    fun findByPostId(postId: UUID): List<OwnerClaim>
}
