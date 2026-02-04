package com.petmatch.repository

import com.petmatch.model.VetPhoto
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface VetPhotoRepository : JpaRepository<VetPhoto, UUID>
