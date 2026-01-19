package com.petmatch.app.dto;

import com.petmatch.app.domain.ContactVisibility;
import com.petmatch.app.domain.PostStatus;
import com.petmatch.app.domain.PostType;
import java.time.Instant;
import java.util.UUID;

public class PostResponse {
  private UUID id;
  private PostType type;
  private PostStatus status;
  private String petName;
  private String description;
  private ContactVisibility contactVisibility;
  private String contactPhone;
  private String contactEmail;
  private String photoUrl;
  private Double locationLat;
  private Double locationLng;
  private Instant createdAt;
  private UUID createdBy;

  public PostResponse(UUID id, PostType type, PostStatus status, String petName, String description,
                      ContactVisibility contactVisibility, String contactPhone, String contactEmail,
                      String photoUrl, Double locationLat, Double locationLng, Instant createdAt,
                      UUID createdBy) {
    this.id = id;
    this.type = type;
    this.status = status;
    this.petName = petName;
    this.description = description;
    this.contactVisibility = contactVisibility;
    this.contactPhone = contactPhone;
    this.contactEmail = contactEmail;
    this.photoUrl = photoUrl;
    this.locationLat = locationLat;
    this.locationLng = locationLng;
    this.createdAt = createdAt;
    this.createdBy = createdBy;
  }

  public UUID getId() {
    return id;
  }

  public PostType getType() {
    return type;
  }

  public PostStatus getStatus() {
    return status;
  }

  public String getPetName() {
    return petName;
  }

  public String getDescription() {
    return description;
  }

  public ContactVisibility getContactVisibility() {
    return contactVisibility;
  }

  public String getContactPhone() {
    return contactPhone;
  }

  public String getContactEmail() {
    return contactEmail;
  }

  public String getPhotoUrl() {
    return photoUrl;
  }

  public Double getLocationLat() {
    return locationLat;
  }

  public Double getLocationLng() {
    return locationLng;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public UUID getCreatedBy() {
    return createdBy;
  }
}
