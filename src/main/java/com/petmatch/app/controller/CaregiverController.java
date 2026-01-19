package com.petmatch.app.controller;

import com.petmatch.app.domain.CaregiverProfile;
import com.petmatch.app.domain.ReviewTargetType;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.CaregiverProfileRequest;
import com.petmatch.app.dto.ReviewRequest;
import com.petmatch.app.service.CaregiverService;
import com.petmatch.app.service.CurrentUserService;
import com.petmatch.app.service.ReviewService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/caregivers")
public class CaregiverController {
  private final CaregiverService caregiverService;
  private final ReviewService reviewService;
  private final CurrentUserService currentUserService;

  public CaregiverController(CaregiverService caregiverService,
                             ReviewService reviewService,
                             CurrentUserService currentUserService) {
    this.caregiverService = caregiverService;
    this.reviewService = reviewService;
    this.currentUserService = currentUserService;
  }

  @PostMapping
  public ResponseEntity<CaregiverProfile> create(@Valid @RequestBody CaregiverProfileRequest request) {
    User user = currentUserService.getCurrentUser();
    return ResponseEntity.ok(caregiverService.create(user, request));
  }

  @GetMapping
  public ResponseEntity<List<CaregiverProfile>> list() {
    return ResponseEntity.ok(caregiverService.list());
  }

  @GetMapping("/{id}")
  public ResponseEntity<CaregiverProfile> get(@PathVariable UUID id) {
    return ResponseEntity.ok(caregiverService.getById(id));
  }

  @PostMapping("/{id}/reviews")
  public ResponseEntity<Void> review(@PathVariable UUID id, @RequestBody ReviewRequest request) {
    User user = currentUserService.getCurrentUser();
    reviewService.addReview(ReviewTargetType.CAREGIVER, id, user, request);
    return ResponseEntity.ok().build();
  }
}
