package com.petmatch.app.service;

import com.petmatch.app.domain.DeviceToken;
import com.petmatch.app.domain.TrustedDevice;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.AuthUserResponse;
import com.petmatch.app.dto.DeviceTokenRequest;
import com.petmatch.app.dto.LoginRequest;
import com.petmatch.app.dto.SignupRequest;
import com.petmatch.app.repo.DeviceTokenRepository;
import com.petmatch.app.repo.TrustedDeviceRepository;
import com.petmatch.app.repo.UserRepository;
import jakarta.servlet.http.HttpSession;
import java.time.Instant;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
  private final UserRepository userRepository;
  private final TrustedDeviceRepository trustedDeviceRepository;
  private final DeviceTokenRepository deviceTokenRepository;
  private final PasswordEncoder passwordEncoder;
  private final AuthenticationManager authenticationManager;
  private final CaptchaService captchaService;

  public AuthService(UserRepository userRepository,
                     TrustedDeviceRepository trustedDeviceRepository,
                     DeviceTokenRepository deviceTokenRepository,
                     PasswordEncoder passwordEncoder,
                     AuthenticationManager authenticationManager,
                     CaptchaService captchaService) {
    this.userRepository = userRepository;
    this.trustedDeviceRepository = trustedDeviceRepository;
    this.deviceTokenRepository = deviceTokenRepository;
    this.passwordEncoder = passwordEncoder;
    this.authenticationManager = authenticationManager;
    this.captchaService = captchaService;
  }

  public AuthUserResponse signup(SignupRequest request) {
    if (!captchaService.verify(request.getCaptchaToken())) {
      throw new IllegalArgumentException("Captcha validation failed");
    }
    userRepository.findByEmail(request.getEmail()).ifPresent(existing -> {
      throw new IllegalStateException("Email already registered");
    });

    User user = new User();
    user.setName(request.getName());
    user.setEmail(request.getEmail());
    user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
    user.setPhone(request.getPhone());
    user.setRole(request.getRole());

    User saved = userRepository.save(user);
    return toResponse(saved);
  }

  @Transactional
  public AuthUserResponse login(LoginRequest request, HttpSession session) {
    if (!captchaService.verify(request.getCaptchaToken())) {
      throw new IllegalArgumentException("Captcha validation failed");
    }

    var authentication = authenticationManager.authenticate(
      new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
    );
    SecurityContextHolder.getContext().setAuthentication(authentication);

    User user = userRepository.findByEmail(request.getEmail())
      .orElseThrow(() -> new IllegalStateException("User not found"));

    if (request.isTrustDevice()) {
      TrustedDevice device = new TrustedDevice();
      device.setUser(user);
      device.setDeviceId(request.getDeviceId());
      device.setDeviceName(request.getDeviceName());
      device.setLastUsedAt(Instant.now());
      trustedDeviceRepository.save(device);
    }

    int sessionSeconds = request.isKeepLoggedIn() ? (int) (30L * 24 * 60 * 60) : 300;
    session.setMaxInactiveInterval(sessionSeconds);

    return toResponse(user);
  }

  public void registerDeviceToken(User user, DeviceTokenRequest request) {
    deviceTokenRepository.findByToken(request.getToken()).ifPresentOrElse(existing -> {
      existing.setUser(user);
      existing.setPlatform(request.getPlatform());
      deviceTokenRepository.save(existing);
    }, () -> {
      DeviceToken token = new DeviceToken();
      token.setUser(user);
      token.setToken(request.getToken());
      token.setPlatform(request.getPlatform());
      deviceTokenRepository.save(token);
    });
  }

  private AuthUserResponse toResponse(User user) {
    return new AuthUserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole(), user.getPoints());
  }
}
