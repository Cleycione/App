package com.petmatch.repository

import com.petmatch.model.Vaccine
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface VaccineRepository : JpaRepository<Vaccine, UUID>
