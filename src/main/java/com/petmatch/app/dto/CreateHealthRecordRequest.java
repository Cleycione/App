package com.petmatch.app.dto;

import com.petmatch.app.domain.HealthRecordType;
import java.time.LocalDate;

public class CreateHealthRecordRequest {
  private HealthRecordType type;
  private String title;
  private String details;
  private LocalDate eventDate;
  private String attachmentUrl;

  public HealthRecordType getType() {
    return type;
  }

  public void setType(HealthRecordType type) {
    this.type = type;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public String getDetails() {
    return details;
  }

  public void setDetails(String details) {
    this.details = details;
  }

  public LocalDate getEventDate() {
    return eventDate;
  }

  public void setEventDate(LocalDate eventDate) {
    this.eventDate = eventDate;
  }

  public String getAttachmentUrl() {
    return attachmentUrl;
  }

  public void setAttachmentUrl(String attachmentUrl) {
    this.attachmentUrl = attachmentUrl;
  }
}
