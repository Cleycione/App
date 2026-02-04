package com.petmatch.repository

import com.petmatch.model.TrustedDevice
import org.springframework.data.jpa.repository.JpaRepository
import java.util.Optional
import java.util.UUID

interface TrustedDeviceRepository : JpaRepository<TrustedDevice, UUID> {
    fun findByUserIdAndDeviceId(userId: UUID, deviceId: String): Optional<TrustedDevice>
}
