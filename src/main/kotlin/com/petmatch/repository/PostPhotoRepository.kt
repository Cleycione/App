package com.petmatch.repository

import com.petmatch.model.PostPhoto
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface PostPhotoRepository : JpaRepository<PostPhoto, UUID> {
    fun findByPostIdIn(postIds: List<UUID>): List<PostPhoto>
}
