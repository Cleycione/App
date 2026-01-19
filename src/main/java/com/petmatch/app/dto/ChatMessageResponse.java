package com.petmatch.app.dto;

import java.time.Instant;
import java.util.UUID;

public class ChatMessageResponse {
  private UUID id;
  private UUID roomId;
  private UUID senderId;
  private String content;
  private Instant createdAt;

  public ChatMessageResponse(UUID id, UUID roomId, UUID senderId, String content, Instant createdAt) {
    this.id = id;
    this.roomId = roomId;
    this.senderId = senderId;
    this.content = content;
    this.createdAt = createdAt;
  }

  public UUID getId() {
    return id;
  }

  public UUID getRoomId() {
    return roomId;
  }

  public UUID getSenderId() {
    return senderId;
  }

  public String getContent() {
    return content;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }
}
