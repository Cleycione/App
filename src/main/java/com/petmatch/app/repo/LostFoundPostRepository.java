package com.petmatch.app.repo;

import com.petmatch.app.domain.LostFoundPost;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LostFoundPostRepository extends JpaRepository<LostFoundPost, UUID> {
}
