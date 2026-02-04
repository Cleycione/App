package com.petmatch.repository

import com.petmatch.model.PostUpdate
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface PostUpdateRepository : JpaRepository<PostUpdate, UUID>
