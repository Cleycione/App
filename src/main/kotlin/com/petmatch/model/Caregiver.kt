package com.petmatch.model

import com.petmatch.util.GeoPointListener
import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.ElementCollection
import jakarta.persistence.Entity
import jakarta.persistence.EntityListeners
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.AttributeOverride
import jakarta.persistence.AttributeOverrides
import jakarta.persistence.Embedded
import jakarta.persistence.FetchType
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import org.locationtech.jts.geom.Point

@Entity
@Table(name = "caregivers")
@EntityListeners(GeoPointListener::class)
class Caregiver(
    @Column(nullable = false)
    var name: String,
    var photoUrl: String? = null,
    @Column(nullable = false)
    var rating: Double = 0.0,
    @Column(nullable = false)
    var reviewCount: Int = 0,
    @AttributeOverrides(
        AttributeOverride(name = "neighborhood", column = Column(name = "location_neighborhood")),
        AttributeOverride(name = "city", column = Column(name = "location_city")),
        AttributeOverride(name = "state", column = Column(name = "location_state")),
        AttributeOverride(name = "address", column = Column(name = "location_address")),
        AttributeOverride(name = "latitude", column = Column(name = "location_latitude")),
        AttributeOverride(name = "longitude", column = Column(name = "location_longitude"))
    )
    @Embedded
    var location: LocationEmbeddable = LocationEmbeddable(),
    @Column(columnDefinition = "geography(Point,4326)")
    var point: Point? = null,
    @Column(nullable = false)
    var verified: Boolean = false,
    @Column(nullable = false)
    var acceptsEmergency: Boolean = false,
    @Column(nullable = false)
    var available: Boolean = true,
    var experience: String? = null,
    @ElementCollection
    @Enumerated(EnumType.STRING)
    var petsAccepted: MutableSet<Species> = mutableSetOf(),
    @ElementCollection
    @Enumerated(EnumType.STRING)
    var sizeAccepted: MutableSet<PetSize> = mutableSetOf(),
    var availability: String? = null,
    var rules: String? = null
) : AuditedEntity(), GeoLocated {

    @OneToMany(mappedBy = "caregiver", cascade = [CascadeType.ALL], orphanRemoval = true)
    var photos: MutableList<CaregiverPhoto> = mutableListOf()

    @OneToMany(mappedBy = "caregiver", cascade = [CascadeType.ALL], orphanRemoval = true)
    var reviews: MutableList<CaregiverReview> = mutableListOf()

    override fun getLatitude(): Double? = location.latitude
    override fun getLongitude(): Double? = location.longitude
    override fun setGeoPoint(point: Point?) {
        this.point = point
    }
}
