package com.petmatch.dto

import java.math.BigDecimal

data class PartnerResponse(
    val id: String,
    val name: String,
    val category: String,
    val logoUrl: String?,
    val rating: Double,
    val reviewCount: Int,
    val neighborhood: String?,
    val city: String?,
    val state: String?,
    val latitude: Double?,
    val longitude: Double?,
    val distanceKm: Double?,
    val description: String?,
    val phone: String?,
    val showPhone: Boolean,
    val hours: String?,
    val delivery: Boolean,
    val products: List<ProductResponse>,
    val reviews: List<ReviewResponse>
)

data class ProductResponse(
    val id: String,
    val name: String,
    val category: String,
    val price: BigDecimal,
    val availability: String,
    val imageUrl: String?
)
