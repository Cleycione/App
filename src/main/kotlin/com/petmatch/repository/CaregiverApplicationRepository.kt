package com.petmatch.repository

import com.petmatch.model.CaregiverApplication
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface CaregiverApplicationRepository : JpaRepository<CaregiverApplication, UUID>

