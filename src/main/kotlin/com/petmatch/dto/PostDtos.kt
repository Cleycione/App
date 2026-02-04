package com.petmatch.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.time.OffsetDateTime

data class PostCreateRequest(
    @field:NotBlank val status: String,
    val photos: List<String> = emptyList(),
    val neighborhood: String? = null,
    val city: String? = null,
    val state: String? = null,
    @field:NotNull val latitude: Double,
    @field:NotNull val longitude: Double,
    @field:NotNull val occurredAt: OffsetDateTime,
    val species: String? = null,
    val size: String? = null,
    val color: String? = null,
    val characteristics: String? = null,
    val observations: String? = null,
    val hasCollar: Boolean = false,
    val injured: Boolean = false,
    val injuryDetails: String? = null,
    val contactAddress: String? = null,
    val contactPhone: String? = null,
    @field:NotBlank val occurrenceType: String
)

data class PostUpdateRequest(
    val status: String? = null,
    val photos: List<String>? = null,
    val neighborhood: String? = null,
    val city: String? = null,
    val state: String? = null,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val occurredAt: OffsetDateTime? = null,
    val species: String? = null,
    val size: String? = null,
    val color: String? = null,
    val characteristics: String? = null,
    val observations: String? = null,
    val hasCollar: Boolean? = null,
    val injured: Boolean? = null,
    val injuryDetails: String? = null,
    val contactAddress: String? = null,
    val contactPhone: String? = null,
    val occurrenceType: String? = null
)

data class PostResponse(
    val id: String,
    val status: String,
    val photos: List<String>,
    val neighborhood: String?,
    val city: String?,
    val state: String?,
    val latitude: Double?,
    val longitude: Double?,
    val distanceKm: Double?,
    val occurredAt: OffsetDateTime,
    val species: String?,
    val size: String?,
    val color: String?,
    val characteristics: String?,
    val observations: String?,
    val hasCollar: Boolean,
    val injured: Boolean,
    val injuryDetails: String?,
    val contactAddress: String?,
    val contactPhone: String?,
    val occurrenceType: String,
    val updates: List<PostUpdateResponse>
)

data class PostUpdateResponse(
    val id: String,
    val message: String,
    val createdAt: OffsetDateTime
)

data class OwnerClaimRequest(
    @field:NotBlank val animalName: String,
    @field:NotBlank val specificCharacteristics: String,
    @field:NotBlank val lastSeenInfo: String,
    val proofPhotoUrl: String? = null,
    val additionalInfo: String? = null
)

data class OwnerClaimResponse(
    val id: String,
    val postId: String,
    val userId: String,
    val animalName: String,
    val specificCharacteristics: String,
    val lastSeenInfo: String,
    val proofPhotoUrl: String?,
    val additionalInfo: String?,
    val status: String
)

data class ClaimStatusResponse(
    val id: String,
    val status: String
)
