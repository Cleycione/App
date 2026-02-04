package com.petmatch.repository

import com.petmatch.model.VetApplication
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface VetApplicationRepository : JpaRepository<VetApplication, UUID>

