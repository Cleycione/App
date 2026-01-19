package com.petmatch.app.dto;

import java.util.UUID;

public class ChatMessageRequest {
  private UUID roomId;
  private String content;

  public UUID getRoomId() {
    return roomId;
  }

  public void setRoomId(UUID roomId) {
    this.roomId = roomId;
  }

  public String getContent() {
    return content;
  }

  public void setContent(String content) {
    this.content = content;
  }
}
