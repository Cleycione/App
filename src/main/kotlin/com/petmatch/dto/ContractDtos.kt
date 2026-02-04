package com.petmatch.dto

data class ApplicationStatusResponse(
    val id: String,
    val status: String
)

data class CaregiverApplicationRequest(
    val name: String,
    val phone: String,
    val email: String,
    val address: String,
    val experience: String,
    val petsAccepted: List<String>,
    val sizesAccepted: List<String>,
    val availability: String,
    val emergency: Boolean,
    val observations: String? = null,
    val photos: List<String> = emptyList()
)

data class VetApplicationRequest(
    val name: String,
    val photoUrl: String? = null,
    val specialties: List<String> = emptyList(),
    val description: String? = null,
    val phone: String? = null,
    val showPhone: Boolean = true,
    val hours: String? = null,
    val acceptsEmergency: Boolean = false,
    val neighborhood: String? = null,
    val crmv: String,
    val location: String? = null,
    val documentUrl: String? = null,
    val privacyConsent: Boolean
)

data class ClinicApplicationRequest(
    val name: String,
    val logoUrl: String? = null,
    val cnpj: String,
    val technicalManager: String,
    val crmv: String,
    val specialties: List<String> = emptyList(),
    val description: String? = null,
    val phone: String? = null,
    val showPhone: Boolean = true,
    val hours: String? = null,
    val emergency24h: Boolean = false,
    val acceptsEmergency: Boolean = false,
    val neighborhood: String? = null,
    val location: String? = null,
    val photos: List<String> = emptyList(),
    val privacyConsent: Boolean
)

data class PartnerCreateRequest(
    val name: String,
    val logoUrl: String? = null,
    val category: String,
    val description: String? = null,
    val phone: String? = null,
    val showPhone: Boolean = true,
    val email: String? = null,
    val hours: String? = null,
    val delivery: Boolean = false,
    val neighborhood: String? = null,
    val cnpj: String? = null,
    val location: String? = null,
    val privacyConsent: Boolean = false
)

data class PartnerProductCreateRequest(
    val name: String,
    val category: String,
    val price: String,
    val availability: String,
    val imageUrl: String? = null
)

data class PartnerProductUpdateRequest(
    val price: String? = null,
    val availability: String? = null
)

data class ReviewCreateRequest(
    val rating: Int,
    val comment: String? = null
)

data class ChatResponse(
    val id: String
)

data class ChatMessageCreateRequest(
    val type: String,
    val content: String
)

data class ChatMessageItemResponse(
    val id: String,
    val type: String,
    val content: String,
    val createdAt: String
)
