package com.petmatch.dto

data class HealthCardRequest(
    val birthDate: String? = null,
    val isEstimatedDate: Boolean = false,
    val isCastrated: Boolean = false,
    val hasMicrochip: Boolean = false,
    val microchipCode: String? = null,
    val address: String? = null,
    val vaccines: List<VaccineRequest> = emptyList(),
    val conditions: List<ConditionRequest> = emptyList()
)

data class VaccineRequest(
    val name: String,
    val appliedDate: String? = null,
    val nextDose: String? = null,
    val notes: String? = null,
    val proofUploaded: Boolean = false
)

data class ConditionRequest(
    val name: String,
    val inTreatment: Boolean = false,
    val medication: String? = null,
    val startDate: String? = null
)

data class HealthCardResponse(
    val id: String,
    val petId: String,
    val birthDate: String?,
    val isEstimatedDate: Boolean,
    val isCastrated: Boolean,
    val hasMicrochip: Boolean,
    val microchipCode: String?,
    val address: String?,
    val vaccines: List<VaccineResponse>,
    val conditions: List<ConditionResponse>
)

data class VaccineResponse(
    val id: String,
    val name: String,
    val appliedDate: String?,
    val nextDose: String?,
    val notes: String?,
    val proofUploaded: Boolean
)

data class ConditionResponse(
    val id: String,
    val name: String,
    val inTreatment: Boolean,
    val medication: String?,
    val startDate: String?
)
