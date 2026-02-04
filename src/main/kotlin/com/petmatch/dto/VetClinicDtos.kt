package com.petmatch.dto

data class VetClinicResponse(
    val id: String,
    val name: String,
    val type: String,
    val photoUrl: String?,
    val rating: Double,
    val reviewCount: Int,
    val neighborhood: String?,
    val city: String?,
    val state: String?,
    val latitude: Double?,
    val longitude: Double?,
    val distanceKm: Double?,
    val specialties: List<String>,
    val emergency24h: Boolean,
    val acceptsEmergency: Boolean,
    val description: String?,
    val phone: String?,
    val showPhone: Boolean,
    val hours: String?,
    val photos: List<String>,
    val reviews: List<ReviewResponse>
)
