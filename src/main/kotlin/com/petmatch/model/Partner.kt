package com.petmatch.model

import com.petmatch.util.GeoPointListener
import jakarta.persistence.CascadeType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EntityListeners
import jakarta.persistence.AttributeOverride
import jakarta.persistence.AttributeOverrides
import jakarta.persistence.Embedded
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import org.locationtech.jts.geom.Point

@Entity
@Table(name = "partners")
@EntityListeners(GeoPointListener::class)
class Partner(
    @Column(nullable = false)
    var name: String,
    @Column(nullable = false)
    var category: String,
    var logoUrl: String? = null,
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
    var description: String? = null,
    var phone: String? = null,
    @Column(nullable = false)
    var showPhone: Boolean = true,
    var email: String? = null,
    var hours: String? = null,
    @Column(nullable = false)
    var delivery: Boolean = false,
    var cnpj: String? = null,
    var locationText: String? = null,
    @Column(nullable = false)
    var privacyConsent: Boolean = false,
    @Column(nullable = false)
    var status: String = "ACTIVE"
) : AuditedEntity(), GeoLocated {

    @OneToMany(mappedBy = "partner", cascade = [CascadeType.ALL], orphanRemoval = true)
    var products: MutableList<Product> = mutableListOf()

    @OneToMany(mappedBy = "partner", cascade = [CascadeType.ALL], orphanRemoval = true)
    var reviews: MutableList<PartnerReview> = mutableListOf()

    override fun getLatitude(): Double? = location.latitude
    override fun getLongitude(): Double? = location.longitude
    override fun setGeoPoint(point: Point?) {
        this.point = point
    }
}
