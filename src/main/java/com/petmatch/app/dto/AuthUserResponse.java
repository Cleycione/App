package com.petmatch.app.dto;

import com.petmatch.app.domain.UserRole;
import java.util.UUID;

public class AuthUserResponse {
  private UUID id;
  private String name;
  private String email;
  private UserRole role;
  private Integer points;

  public AuthUserResponse(UUID id, String name, String email, UserRole role, Integer points) {
    this.id = id;
    this.name = name;
    this.email = email;
    this.role = role;
    this.points = points;
  }

  public UUID getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getEmail() {
    return email;
  }

  public UserRole getRole() {
    return role;
  }

  public Integer getPoints() {
    return points;
  }
}
