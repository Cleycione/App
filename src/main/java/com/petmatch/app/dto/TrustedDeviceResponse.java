package com.petmatch.app.dto;

import java.time.Instant;
import java.util.UUID;

public class TrustedDeviceResponse {
  private UUID id;
  private String deviceId;
  private String deviceName;
  private Instant lastUsedAt;

  public TrustedDeviceResponse(UUID id, String deviceId, String deviceName, Instant lastUsedAt) {
    this.id = id;
    this.deviceId = deviceId;
    this.deviceName = deviceName;
    this.lastUsedAt = lastUsedAt;
  }

  public UUID getId() {
    return id;
  }

  public String getDeviceId() {
    return deviceId;
  }

  public String getDeviceName() {
    return deviceName;
  }

  public Instant getLastUsedAt() {
    return lastUsedAt;
  }
}
