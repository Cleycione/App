package com.petmatch.model

import org.locationtech.jts.geom.Point

interface GeoLocated {
    fun getLatitude(): Double?
    fun getLongitude(): Double?
    fun setGeoPoint(point: Point?)
}
