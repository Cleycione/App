package com.petmatch.service

import com.petmatch.dto.CouponGenerateRequest
import com.petmatch.dto.CouponResponse
import com.petmatch.dto.WalletResponse
import com.petmatch.dto.WalletTransactionResponse
import com.petmatch.model.Coupon
import com.petmatch.model.CouponStatus
import com.petmatch.model.WalletTransaction
import com.petmatch.model.WalletTransactionType
import com.petmatch.repository.CouponRepository
import com.petmatch.repository.WalletRepository
import com.petmatch.repository.WalletTransactionRepository
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.stereotype.Service
import java.time.LocalDate
import java.time.OffsetDateTime
import java.util.UUID

@Service
class WalletService(
    private val walletRepository: WalletRepository,
    private val walletTransactionRepository: WalletTransactionRepository,
    private val couponRepository: CouponRepository
) {
    fun getWallet(userId: UUID): WalletResponse {
        val wallet = walletRepository.findByUserId(userId) ?: throw NoSuchElementException("Carteira não encontrada")
        val transactions = walletTransactionRepository.findByWalletUserIdOrderByDateDesc(userId, org.springframework.data.domain.Pageable.unpaged())
        val coupons = couponRepository.findByWalletUserIdOrderByValidUntilDesc(userId)
        return WalletResponse(
            balance = wallet.balance,
            totalEarned = wallet.totalEarned,
            totalRedeemed = wallet.totalRedeemed,
            transactions = transactions.content.map {
                WalletTransactionResponse(
                    id = it.id.toString(),
                    type = it.type.name,
                    description = it.description,
                    amount = it.amount,
                    date = it.date.toString(),
                    caseId = it.caseId?.toString(),
                    partnerName = it.partnerName
                )
            },
            coupons = coupons.map { it.toResponse() }
        )
    }

    fun addTransaction(userId: UUID, type: WalletTransactionType, description: String, amount: Int) {
        val wallet = walletRepository.findByUserId(userId) ?: throw NoSuchElementException("Carteira não encontrada")
        if (type == WalletTransactionType.EARN) {
            wallet.balance += amount
            wallet.totalEarned += amount
        } else {
            wallet.balance -= amount
            wallet.totalRedeemed += amount
        }
        wallet.transactions.add(
            WalletTransaction(
                wallet = wallet,
                type = type,
                description = description,
                amount = amount,
                date = OffsetDateTime.now()
            )
        )
        walletRepository.save(wallet)
    }

    fun generateCoupon(userId: UUID, request: CouponGenerateRequest): CouponResponse {
        val wallet = walletRepository.findByUserId(userId) ?: throw NoSuchElementException("Carteira não encontrada")
        val coupon = Coupon(
            wallet = wallet,
            code = "PTN-${UUID.randomUUID().toString().substring(0, 8).uppercase()}",
            partnerName = request.partnerName,
            discount = request.discount,
            validUntil = LocalDate.parse(request.validUntil),
            status = CouponStatus.ACTIVE
        )
        wallet.coupons.add(coupon)
        walletRepository.save(wallet)
        return coupon.toResponse()
    }

    fun listTransactions(userId: UUID, pageable: Pageable): Page<WalletTransactionResponse> =
        walletTransactionRepository.findByWalletUserIdOrderByDateDesc(userId, pageable).map {
            WalletTransactionResponse(
                id = it.id.toString(),
                type = it.type.name,
                description = it.description,
                amount = it.amount,
                date = it.date.toString(),
                caseId = it.caseId?.toString(),
                partnerName = it.partnerName
            )
        }

    private fun Coupon.toResponse() = CouponResponse(
        id = id.toString(),
        code = code,
        partnerName = partnerName,
        discount = discount,
        validUntil = validUntil.toString(),
        status = status.name
    )
}
