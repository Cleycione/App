package com.petmatch.app.dto;

import com.petmatch.app.domain.NotificationType;
import java.time.Instant;
import java.util.UUID;

public class NotificationResponse {
  private UUID id;
  private NotificationType type;
  private String title;
  private String body;
  private boolean read;
  private Instant createdAt;

  public NotificationResponse(UUID id, NotificationType type, String title, String body,
                              boolean read, Instant createdAt) {
    this.id = id;
    this.type = type;
    this.title = title;
    this.body = body;
    this.read = read;
    this.createdAt = createdAt;
  }

  public UUID getId() {
    return id;
  }

  public NotificationType getType() {
    return type;
  }

  public String getTitle() {
    return title;
  }

  public String getBody() {
    return body;
  }

  public boolean isRead() {
    return read;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }
}
