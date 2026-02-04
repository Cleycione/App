package com.petmatch.repository

import com.petmatch.model.CaregiverPhoto
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface CaregiverPhotoRepository : JpaRepository<CaregiverPhoto, UUID>
