package com.petmatch.repository

import com.petmatch.model.DonationPhoto
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface DonationPhotoRepository : JpaRepository<DonationPhoto, UUID> {
    fun findByDonationIdIn(donationIds: List<UUID>): List<DonationPhoto>
}
