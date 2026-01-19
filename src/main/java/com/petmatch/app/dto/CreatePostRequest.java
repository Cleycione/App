package com.petmatch.app.dto;

import com.petmatch.app.domain.ContactVisibility;
import com.petmatch.app.domain.PostType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreatePostRequest {
  @NotNull
  private PostType type;

  @NotBlank
  private String petName;

  private String description;

  private ContactVisibility contactVisibility = ContactVisibility.PUBLIC;
  private String contactPhone;
  private String contactEmail;
  private String photoUrl;

  private Double locationLat;
  private Double locationLng;

  public PostType getType() {
    return type;
  }

  public void setType(PostType type) {
    this.type = type;
  }

  public String getPetName() {
    return petName;
  }

  public void setPetName(String petName) {
    this.petName = petName;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public ContactVisibility getContactVisibility() {
    return contactVisibility;
  }

  public void setContactVisibility(ContactVisibility contactVisibility) {
    this.contactVisibility = contactVisibility;
  }

  public String getContactPhone() {
    return contactPhone;
  }

  public void setContactPhone(String contactPhone) {
    this.contactPhone = contactPhone;
  }

  public String getContactEmail() {
    return contactEmail;
  }

  public void setContactEmail(String contactEmail) {
    this.contactEmail = contactEmail;
  }

  public String getPhotoUrl() {
    return photoUrl;
  }

  public void setPhotoUrl(String photoUrl) {
    this.photoUrl = photoUrl;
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
}
