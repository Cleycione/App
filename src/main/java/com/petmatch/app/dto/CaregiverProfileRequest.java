package com.petmatch.app.dto;

import java.util.List;

public class CaregiverProfileRequest {
  private String bio;
  private Double ratePerDay;
  private Double locationLat;
  private Double locationLng;
  private List<String> photos;

  public String getBio() {
    return bio;
  }

  public void setBio(String bio) {
    this.bio = bio;
  }

  public Double getRatePerDay() {
    return ratePerDay;
  }

  public void setRatePerDay(Double ratePerDay) {
    this.ratePerDay = ratePerDay;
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
