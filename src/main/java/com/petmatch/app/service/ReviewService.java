package com.petmatch.app.service;

import com.petmatch.app.domain.CaregiverProfile;
import com.petmatch.app.domain.PartnerProfile;
import com.petmatch.app.domain.Review;
import com.petmatch.app.domain.ReviewTargetType;
import com.petmatch.app.domain.User;
import com.petmatch.app.domain.VetClinicProfile;
import com.petmatch.app.dto.ReviewRequest;
import com.petmatch.app.repo.CaregiverProfileRepository;
import com.petmatch.app.repo.PartnerProfileRepository;
import com.petmatch.app.repo.ReviewRepository;
import com.petmatch.app.repo.VetClinicProfileRepository;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {
  private final ReviewRepository reviewRepository;
  private final CaregiverProfileRepository caregiverProfileRepository;
  private final VetClinicProfileRepository vetClinicProfileRepository;
  private final PartnerProfileRepository partnerProfileRepository;

  public ReviewService(ReviewRepository reviewRepository,
                       CaregiverProfileRepository caregiverProfileRepository,
                       VetClinicProfileRepository vetClinicProfileRepository,
                       PartnerProfileRepository partnerProfileRepository) {
    this.reviewRepository = reviewRepository;
    this.caregiverProfileRepository = caregiverProfileRepository;
    this.vetClinicProfileRepository = vetClinicProfileRepository;
    this.partnerProfileRepository = partnerProfileRepository;
  }

  public Review addReview(ReviewTargetType targetType, UUID targetId, User author, ReviewRequest request) {
    Review review = new Review();
    review.setTargetType(targetType);
    review.setTargetId(targetId);
    review.setAuthor(author);
    review.setRating(request.getRating());
    review.setComment(request.getComment());

    Review saved = reviewRepository.save(review);
    updateRating(targetType, targetId);
    return saved;
  }

  private void updateRating(ReviewTargetType targetType, UUID targetId) {
    List<Review> reviews = reviewRepository.findByTargetTypeAndTargetId(targetType, targetId);
    double avg = reviews.stream().mapToInt(Review::getRating).average().orElse(0.0);
    int count = reviews.size();

    switch (targetType) {
      case CAREGIVER -> {
        CaregiverProfile profile = caregiverProfileRepository.findById(targetId)
          .orElseThrow(() -> new IllegalArgumentException("Caregiver not found"));
        profile.setRatingAverage(avg);
        profile.setReviewCount(count);
        caregiverProfileRepository.save(profile);
      }
      case VET -> {
        VetClinicProfile profile = vetClinicProfileRepository.findById(targetId)
          .orElseThrow(() -> new IllegalArgumentException("Vet clinic not found"));
        profile.setRatingAverage(avg);
        profile.setReviewCount(count);
        vetClinicProfileRepository.save(profile);
      }
      case PARTNER -> {
        PartnerProfile profile = partnerProfileRepository.findById(targetId)
          .orElseThrow(() -> new IllegalArgumentException("Partner not found"));
        profile.setRatingAverage(avg);
        profile.setReviewCount(count);
        partnerProfileRepository.save(profile);
      }
    }
  }
}
