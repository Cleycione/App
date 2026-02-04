package com.petmatch.dto

import jakarta.validation.constraints.NotBlank

data class PetCreateRequest(
    @field:NotBlank val name: String,
    @field:NotBlank val species: String,
    val breed: String? = null,
    val color: String? = null,
    val size: String? = null,
    val sex: String? = null,
    val age: Int? = null,
    val photoUrl: String? = null,
    val isLost: Boolean = false,
    val lostDate: String? = null,
    val lastSeenLocation: String? = null
)

data class PetUpdateRequest(
    val name: String? = null,
    val species: String? = null,
    val breed: String? = null,
    val color: String? = null,
    val size: String? = null,
    val sex: String? = null,
    val age: Int? = null,
    val photoUrl: String? = null,
    val isLost: Boolean? = null,
    val lostDate: String? = null,
    val lastSeenLocation: String? = null
)

data class PetResponse(
    val id: String,
    val name: String,
    val species: String,
    val breed: String?,
    val color: String?,
    val size: String?,
    val sex: String?,
    val age: Int?,
    val photoUrl: String?,
    val isLost: Boolean,
    val lostDate: String?,
    val lastSeenLocation: String?
)
