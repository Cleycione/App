package com.petmatch.repository

import com.petmatch.model.ClinicApplication
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface ClinicApplicationRepository : JpaRepository<ClinicApplication, UUID>

