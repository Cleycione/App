package com.petmatch.repository

import com.petmatch.model.PartnerReview
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface PartnerReviewRepository : JpaRepository<PartnerReview, UUID>
