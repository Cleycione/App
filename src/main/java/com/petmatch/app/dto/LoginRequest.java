package com.petmatch.app.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginRequest {
  @Email
  @NotBlank
  private String email;

  @NotBlank
  private String password;

  @NotBlank
  private String captchaToken;

  private boolean trustDevice;
  private boolean keepLoggedIn;
  private String deviceId;
  private String deviceName;

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getPassword() {
    return password;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public String getCaptchaToken() {
    return captchaToken;
  }

  public void setCaptchaToken(String captchaToken) {
    this.captchaToken = captchaToken;
  }

  public boolean isTrustDevice() {
    return trustDevice;
  }

  public void setTrustDevice(boolean trustDevice) {
    this.trustDevice = trustDevice;
  }

  public boolean isKeepLoggedIn() {
    return keepLoggedIn;
  }

  public void setKeepLoggedIn(boolean keepLoggedIn) {
    this.keepLoggedIn = keepLoggedIn;
  }

  public String getDeviceId() {
    return deviceId;
  }

  public void setDeviceId(String deviceId) {
    this.deviceId = deviceId;
  }

  public String getDeviceName() {
    return deviceName;
  }

  public void setDeviceName(String deviceName) {
    this.deviceName = deviceName;
  }
}
