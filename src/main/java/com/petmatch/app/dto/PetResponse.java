package com.petmatch.app.dto;

import java.time.Instant;
import java.util.UUID;

public class PetResponse {
  private UUID id;
  private String name;
  private String species;
  private String breed;
  private String gender;
  private Integer age;
  private String photoUrl;
  private Instant createdAt;

  public PetResponse(UUID id, String name, String species, String breed, String gender, Integer age,
                     String photoUrl, Instant createdAt) {
    this.id = id;
    this.name = name;
    this.species = species;
    this.breed = breed;
    this.gender = gender;
    this.age = age;
    this.photoUrl = photoUrl;
    this.createdAt = createdAt;
  }

  public UUID getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getSpecies() {
    return species;
  }

  public String getBreed() {
    return breed;
  }

  public String getGender() {
    return gender;
  }

  public Integer getAge() {
    return age;
  }

  public String getPhotoUrl() {
    return photoUrl;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }
}
