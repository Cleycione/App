package com.petmatch.model

import jakarta.persistence.Embeddable

@Embeddable
data class LocationEmbeddable(
    var neighborhood: String? = null,
    var city: String? = null,
    var state: String? = null,
    var address: String? = null,
    var latitude: Double? = null,
    var longitude: Double? = null
)
