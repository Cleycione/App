package com.petmatch.util

import com.petmatch.model.GeoLocated
import jakarta.persistence.PrePersist
import jakarta.persistence.PreUpdate
import org.locationtech.jts.geom.GeometryFactory
import org.locationtech.jts.geom.Point
import org.locationtech.jts.geom.PrecisionModel

class GeoPointListener {
    private val geometryFactory = GeometryFactory(PrecisionModel(), 4326)

    @PrePersist
    @PreUpdate
    fun updatePoint(target: Any) {
        if (target is GeoLocated) {
            val lat = target.getLatitude()
            val lng = target.getLongitude()
            val point: Point? = if (lat != null && lng != null) {
                geometryFactory.createPoint(org.locationtech.jts.geom.Coordinate(lng, lat))
            } else {
                null
            }
            target.setGeoPoint(point)
        }
    }
}
