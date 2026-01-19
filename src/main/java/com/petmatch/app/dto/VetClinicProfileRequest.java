package com.petmatch.app.dto;

import java.util.List;

public class VetClinicProfileRequest {
  private String clinicName;
  private List<String> specialties;
  private Double locationLat;
  private Double locationLng;
  private List<String> photos;

  public String getClinicName() {
    return clinicName;
  }

  public void setClinicName(String clinicName) {
    this.clinicName = clinicName;
  }

  public List<String> getSpecialties() {
    return specialties;
  }

  public void setSpecialties(List<String> specialties) {
    this.specialties = specialties;
  }

  public Double getLocationLat() {
    return locationLat;
  }

  public void setLocationLat(Double locationLat) {
    this.locationLat = locationLat;
  }

  public Double getLocationLng() {
    return locationLng;
  }

  public void setLocationLng(Double locationLng) {
    this.locationLng = locationLng;
  }

  public List<String> getPhotos() {
    return photos;
  }

  public void setPhotos(List<String> photos) {
    this.photos = photos;
  }
}
