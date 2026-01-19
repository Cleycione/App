package com.petmatch.app.service;

import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CaptchaService {
  private final RestTemplate restTemplate = new RestTemplate();

  @Value("${app.captcha.provider}")
  private String provider;

  @Value("${app.captcha.secret}")
  private String secret;

  @Value("${app.captcha.allow-bypass:true}")
  private boolean allowBypass;

  public boolean verify(String token) {
    if (secret == null || secret.isBlank()) {
      return allowBypass;
    }

    String endpoint = getEndpoint();
    ResponseEntity<CaptchaResponse> response = restTemplate.postForEntity(
      endpoint + "?secret={secret}&response={token}",
      null,
      CaptchaResponse.class,
      Map.of("secret", secret, "token", token)
    );

    return response.getBody() != null && response.getBody().isSuccess();
  }

  private String getEndpoint() {
    if ("hcaptcha".equalsIgnoreCase(provider)) {
      return "https://hcaptcha.com/siteverify";
    }
    return "https://www.google.com/recaptcha/api/siteverify";
  }

  private record CaptchaResponse(Boolean success) {
    public Boolean success() {
      return success;
    }

    public boolean isSuccess() {
      return Boolean.TRUE.equals(success);
    }
  }
}
