package com.petmatch.repository

import com.petmatch.model.Coupon
import org.springframework.data.jpa.repository.JpaRepository
import java.util.UUID

interface CouponRepository : JpaRepository<Coupon, UUID> {
    fun findByWalletUserIdOrderByValidUntilDesc(userId: UUID): List<Coupon>
}
