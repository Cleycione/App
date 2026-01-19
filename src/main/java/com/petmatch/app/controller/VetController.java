package com.petmatch.app.controller;

import com.petmatch.app.domain.ReviewTargetType;
import com.petmatch.app.domain.User;
import com.petmatch.app.domain.VetClinicProfile;
import com.petmatch.app.dto.ReviewRequest;
import com.petmatch.app.dto.VetClinicProfileRequest;
import com.petmatch.app.service.CurrentUserService;
import com.petmatch.app.service.ReviewService;
import com.petmatch.app.service.VetService;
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
@RequestMapping("/api/vets")
public class VetController {
  private final VetService vetService;
  private final ReviewService reviewService;
  private final CurrentUserService currentUserService;

  public VetController(VetService vetService,
                       ReviewService reviewService,
                       CurrentUserService currentUserService) {
    this.vetService = vetService;
    this.reviewService = reviewService;
    this.currentUserService = currentUserService;
  }

  @PostMapping
  public ResponseEntity<VetClinicProfile> create(@Valid @RequestBody VetClinicProfileRequest request) {
    User user = currentUserService.getCurrentUser();
    return ResponseEntity.ok(vetService.create(user, request));
  }

  @GetMapping
  public ResponseEntity<List<VetClinicProfile>> list() {
    return ResponseEntity.ok(vetService.list());
  }

  @GetMapping("/{id}")
  public ResponseEntity<VetClinicProfile> get(@PathVariable UUID id) {
    return ResponseEntity.ok(vetService.getById(id));
  }

  @PostMapping("/{id}/reviews")
  public ResponseEntity<Void> review(@PathVariable UUID id, @RequestBody ReviewRequest request) {
    User user = currentUserService.getCurrentUser();
    reviewService.addReview(ReviewTargetType.VET, id, user, request);
    return ResponseEntity.ok().build();
  }
}
