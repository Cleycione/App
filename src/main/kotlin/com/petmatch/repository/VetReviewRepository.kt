package com.petmatch.repository

import com.petmatch.model.VetReview
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface VetReviewRepository : JpaRepository<VetReview, UUID>
