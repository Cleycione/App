package com.petmatch.dto

data class CaregiverResponse(
    val id: String,
    val name: String,
    val photoUrl: String?,
    val rating: Double,
    val reviewCount: Int,
    val neighborhood: String?,
    val city: String?,
    val state: String?,
    val latitude: Double?,
    val longitude: Double?,
    val distanceKm: Double?,
    val verified: Boolean,
    val acceptsEmergency: Boolean,
    val available: Boolean,
    val experience: String?,
    val petsAccepted: List<String>,
    val sizeAccepted: List<String>,
    val availability: String?,
    val rules: String?,
    val photos: List<String>,
    val reviews: List<ReviewResponse>
)

data class ReviewResponse(
    val userName: String,
    val rating: Double,
    val comment: String?,
    val date: String
)
