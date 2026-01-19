package com.petmatch.app.dto;

import com.petmatch.app.domain.DonationStatus;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

public class DonationResponse {
  private UUID id;
  private String title;
  private String description;
  private DonationStatus status;
  private Double locationLat;
  private Double locationLng;
  private List<String> photos;
  private Instant createdAt;
  private UUID donorId;

  public DonationResponse(UUID id, String title, String description, DonationStatus status,
                          Double locationLat, Double locationLng, List<String> photos,
                          Instant createdAt, UUID donorId) {
    this.id = id;
    this.title = title;
    this.description = description;
    this.status = status;
    this.locationLat = locationLat;
    this.locationLng = locationLng;
    this.photos = photos;
    this.createdAt = createdAt;
    this.donorId = donorId;
  }

  public UUID getId() {
    return id;
  }

  public String getTitle() {
    return title;
  }

  public String getDescription() {
    return description;
  }

  public DonationStatus getStatus() {
    return status;
  }

  public Double getLocationLat() {
    return locationLat;
  }

  public Double getLocationLng() {
    return locationLng;
  }

  public List<String> getPhotos() {
    return photos;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public UUID getDonorId() {
    return donorId;
  }
}
