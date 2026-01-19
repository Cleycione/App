package com.petmatch.app.service;

import com.petmatch.app.domain.Donation;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.CreateDonationRequest;
import com.petmatch.app.repo.DonationRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class DonationService {
  private final DonationRepository donationRepository;

  public DonationService(DonationRepository donationRepository) {
    this.donationRepository = donationRepository;
  }

  public Donation create(User donor, CreateDonationRequest request) {
    Donation donation = new Donation();
    donation.setDonor(donor);
    donation.setTitle(request.getTitle());
    donation.setDescription(request.getDescription());
    donation.setLocationLat(request.getLocationLat());
    donation.setLocationLng(request.getLocationLng());
    if (request.getPhotos() != null) {
      donation.setPhotos(request.getPhotos());
    }
    return donationRepository.save(donation);
  }

  public List<Donation> listAll() {
    return donationRepository.findAll();
  }

  public List<Donation> listByUser(User user) {
    return donationRepository.findByDonor(user);
  }

  public Donation getById(UUID id) {
    return donationRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Donation not found"));
  }
}
