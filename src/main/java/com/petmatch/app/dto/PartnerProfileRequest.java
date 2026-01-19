package com.petmatch.app.dto;

public class PartnerProfileRequest {
  private String businessName;
  private String description;
  private Double locationLat;
  private Double locationLng;
  private String logoUrl;

  public String getBusinessName() {
    return businessName;
  }

  public void setBusinessName(String businessName) {
    this.businessName = businessName;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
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

  public String getLogoUrl() {
    return logoUrl;
  }

  public void setLogoUrl(String logoUrl) {
    this.logoUrl = logoUrl;
  }
}
