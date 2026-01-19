package com.petmatch.app.controller;

import com.petmatch.app.domain.Donation;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.CreateDonationRequest;
import com.petmatch.app.dto.DonationResponse;
import com.petmatch.app.service.CurrentUserService;
import com.petmatch.app.service.DonationService;
import com.petmatch.app.service.NotificationService;
import com.petmatch.app.domain.NotificationType;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/donations")
public class DonationController {
  private final DonationService donationService;
  private final CurrentUserService currentUserService;
  private final NotificationService notificationService;

  public DonationController(DonationService donationService,
                            CurrentUserService currentUserService,
                            NotificationService notificationService) {
    this.donationService = donationService;
    this.currentUserService = currentUserService;
    this.notificationService = notificationService;
  }

  @PostMapping
  public ResponseEntity<DonationResponse> create(@Valid @RequestBody CreateDonationRequest request) {
    User user = currentUserService.getCurrentUser();
    Donation donation = donationService.create(user, request);
    notificationService.notifyAllUsers(NotificationType.ALERT, "Donation published",
      "A new donation is available in the community");
    return ResponseEntity.ok(toResponse(donation));
  }

  @GetMapping
  public ResponseEntity<List<DonationResponse>> list() {
    List<DonationResponse> donations = donationService.listAll().stream()
      .map(this::toResponse)
      .collect(Collectors.toList());
    return ResponseEntity.ok(donations);
  }

  @GetMapping("/mine")
  public ResponseEntity<List<DonationResponse>> listMine() {
    User user = currentUserService.getCurrentUser();
    List<DonationResponse> donations = donationService.listByUser(user).stream()
      .map(this::toResponse)
      .collect(Collectors.toList());
    return ResponseEntity.ok(donations);
  }

  @GetMapping("/{id}")
  public ResponseEntity<DonationResponse> get(@PathVariable UUID id) {
    return ResponseEntity.ok(toResponse(donationService.getById(id)));
  }

  private DonationResponse toResponse(Donation donation) {
    return new DonationResponse(donation.getId(), donation.getTitle(), donation.getDescription(),
      donation.getStatus(), donation.getLocationLat(), donation.getLocationLng(),
      donation.getPhotos(), donation.getCreatedAt(), donation.getDonor().getId());
  }
}
