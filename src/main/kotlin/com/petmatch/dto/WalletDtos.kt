package com.petmatch.dto

data class WalletResponse(
    val balance: Int,
    val totalEarned: Int,
    val totalRedeemed: Int,
    val transactions: List<WalletTransactionResponse>,
    val coupons: List<CouponResponse>
)

data class WalletTransactionResponse(
    val id: String,
    val type: String,
    val description: String,
    val amount: Int,
    val date: String,
    val caseId: String?,
    val partnerName: String?
)

data class CouponResponse(
    val id: String,
    val code: String,
    val partnerName: String,
    val discount: String,
    val validUntil: String,
    val status: String
)

data class CouponGenerateRequest(
    val partnerName: String,
    val discount: String,
    val validUntil: String
)
