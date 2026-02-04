package com.petmatch.repository

import com.petmatch.model.CaregiverReview
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface CaregiverReviewRepository : JpaRepository<CaregiverReview, UUID>
