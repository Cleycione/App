package com.petmatch.app.controller;

import com.petmatch.app.domain.PartnerProduct;
import com.petmatch.app.domain.PartnerProfile;
import com.petmatch.app.domain.ReviewTargetType;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.PartnerProductRequest;
import com.petmatch.app.dto.PartnerProfileRequest;
import com.petmatch.app.dto.ReviewRequest;
import com.petmatch.app.service.CurrentUserService;
import com.petmatch.app.service.PartnerService;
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
@RequestMapping("/api/partners")
public class PartnerController {
  private final PartnerService partnerService;
  private final ReviewService reviewService;
  private final CurrentUserService currentUserService;

  public PartnerController(PartnerService partnerService,
                           ReviewService reviewService,
                           CurrentUserService currentUserService) {
    this.partnerService = partnerService;
    this.reviewService = reviewService;
    this.currentUserService = currentUserService;
  }

  @PostMapping
  public ResponseEntity<PartnerProfile> create(@Valid @RequestBody PartnerProfileRequest request) {
    User user = currentUserService.getCurrentUser();
    return ResponseEntity.ok(partnerService.create(user, request));
  }

  @GetMapping
  public ResponseEntity<List<PartnerProfile>> list() {
    return ResponseEntity.ok(partnerService.list());
  }

  @GetMapping("/{id}")
  public ResponseEntity<PartnerProfile> get(@PathVariable UUID id) {
    return ResponseEntity.ok(partnerService.getById(id));
  }

  @PostMapping("/{id}/reviews")
  public ResponseEntity<Void> review(@PathVariable UUID id, @RequestBody ReviewRequest request) {
    User user = currentUserService.getCurrentUser();
    reviewService.addReview(ReviewTargetType.PARTNER, id, user, request);
    return ResponseEntity.ok().build();
  }

  @PostMapping("/{id}/products")
  public ResponseEntity<PartnerProduct> addProduct(@PathVariable UUID id,
                                                   @RequestBody PartnerProductRequest request) {
    PartnerProfile partner = partnerService.getById(id);
    return ResponseEntity.ok(partnerService.addProduct(partner, request));
  }

  @GetMapping("/{id}/products")
  public ResponseEntity<List<PartnerProduct>> listProducts(@PathVariable UUID id) {
    PartnerProfile partner = partnerService.getById(id);
    return ResponseEntity.ok(partnerService.listProducts(partner));
  }
}
