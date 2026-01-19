package com.petmatch.app.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.util.UUID;

@Entity
@Table(name = "accessibility_settings")
public class AccessibilitySettings {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(nullable = false)
  private User user;

  private boolean darkMode;
  private double fontScale = 1.0;
  private boolean highContrast;

  public UUID getId() {
    return id;
  }

  public void setId(UUID id) {
    this.id = id;
  }

  public User getUser() {
    return user;
  }

  public void setUser(User user) {
    this.user = user;
  }

  public boolean isDarkMode() {
    return darkMode;
  }

  public void setDarkMode(boolean darkMode) {
    this.darkMode = darkMode;
  }

  public double getFontScale() {
    return fontScale;
  }

  public void setFontScale(double fontScale) {
    this.fontScale = fontScale;
  }

  public boolean isHighContrast() {
    return highContrast;
  }

  public void setHighContrast(boolean highContrast) {
    this.highContrast = highContrast;
  }
}
