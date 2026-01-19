package com.petmatch.app.controller;

import com.petmatch.app.domain.TrustedDevice;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.AuthUserResponse;
import com.petmatch.app.dto.DeviceTokenRequest;
import com.petmatch.app.dto.LoginRequest;
import com.petmatch.app.dto.SignupRequest;
import com.petmatch.app.dto.TrustedDeviceResponse;
import com.petmatch.app.repo.TrustedDeviceRepository;
import com.petmatch.app.service.AuthService;
import com.petmatch.app.service.CurrentUserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
  private final AuthService authService;
  private final CurrentUserService currentUserService;
  private final TrustedDeviceRepository trustedDeviceRepository;

  public AuthController(AuthService authService,
                        CurrentUserService currentUserService,
                        TrustedDeviceRepository trustedDeviceRepository) {
    this.authService = authService;
    this.currentUserService = currentUserService;
    this.trustedDeviceRepository = trustedDeviceRepository;
  }

  @PostMapping("/signup")
  public ResponseEntity<AuthUserResponse> signup(@Valid @RequestBody SignupRequest request) {
    return ResponseEntity.ok(authService.signup(request));
  }

  @PostMapping("/login")
  public ResponseEntity<AuthUserResponse> login(@Valid @RequestBody LoginRequest request, HttpSession session) {
    return ResponseEntity.ok(authService.login(request, session));
  }

  @PostMapping("/logout")
  public ResponseEntity<Void> logout(HttpServletRequest request) {
    SecurityContextHolder.clearContext();
    request.getSession().invalidate();
    return ResponseEntity.noContent().build();
  }

  @GetMapping("/me")
  public ResponseEntity<AuthUserResponse> me() {
    User user = currentUserService.getCurrentUser();
    return ResponseEntity.ok(new AuthUserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole(), user.getPoints()));
  }

  @GetMapping("/trusted-devices")
  public ResponseEntity<List<TrustedDeviceResponse>> trustedDevices() {
    User user = currentUserService.getCurrentUser();
    List<TrustedDeviceResponse> devices = trustedDeviceRepository.findByUser(user).stream()
      .map(device -> new TrustedDeviceResponse(device.getId(), device.getDeviceId(), device.getDeviceName(), device.getLastUsedAt()))
      .collect(Collectors.toList());
    return ResponseEntity.ok(devices);
  }

  @DeleteMapping("/trusted-devices/{id}")
  public ResponseEntity<Void> deleteTrustedDevice(@PathVariable UUID id) {
    User user = currentUserService.getCurrentUser();
    TrustedDevice device = trustedDeviceRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Device not found"));

    if (!device.getUser().getId().equals(user.getId())) {
      return ResponseEntity.status(403).build();
    }

    trustedDeviceRepository.delete(device);
    return ResponseEntity.noContent().build();
  }

  @PostMapping("/device-token")
  public ResponseEntity<Void> registerDeviceToken(@Valid @RequestBody DeviceTokenRequest request) {
    User user = currentUserService.getCurrentUser();
    authService.registerDeviceToken(user, request);
    return ResponseEntity.noContent().build();
  }
}
