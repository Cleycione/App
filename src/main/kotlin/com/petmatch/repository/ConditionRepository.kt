package com.petmatch.repository

import com.petmatch.model.Condition
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface ConditionRepository : JpaRepository<Condition, UUID>
