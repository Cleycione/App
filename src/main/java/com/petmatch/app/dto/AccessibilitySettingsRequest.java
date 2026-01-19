package com.petmatch.app.dto;

public class AccessibilitySettingsRequest {
  private boolean darkMode;
  private double fontScale;
  private boolean highContrast;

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
