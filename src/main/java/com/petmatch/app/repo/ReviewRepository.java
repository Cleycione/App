package com.petmatch.app.repo;

import com.petmatch.app.domain.Review;
import com.petmatch.app.domain.ReviewTargetType;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, UUID> {
  List<Review> findByTargetTypeAndTargetId(ReviewTargetType type, UUID targetId);
}
