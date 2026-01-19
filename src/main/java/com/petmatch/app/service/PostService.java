package com.petmatch.app.service;

import com.petmatch.app.domain.LostFoundPost;
import com.petmatch.app.domain.PostStatus;
import com.petmatch.app.domain.PostType;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.CreatePostRequest;
import com.petmatch.app.repo.LostFoundPostRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class PostService {
  private final LostFoundPostRepository postRepository;

  public PostService(LostFoundPostRepository postRepository) {
    this.postRepository = postRepository;
  }

  public LostFoundPost create(User user, CreatePostRequest request) {
    LostFoundPost post = new LostFoundPost();
    post.setCreatedBy(user);
    post.setType(request.getType());
    post.setPetName(request.getPetName());
    post.setDescription(request.getDescription());
    post.setContactVisibility(request.getContactVisibility());
    post.setContactPhone(request.getContactPhone());
    post.setContactEmail(request.getContactEmail());
    post.setPhotoUrl(request.getPhotoUrl());
    post.setLocationLat(request.getLocationLat());
    post.setLocationLng(request.getLocationLng());

    return postRepository.save(post);
  }

  public List<LostFoundPost> list(Optional<PostType> type, Optional<PostStatus> status,
                                 Optional<Double> lat, Optional<Double> lng,
                                 Optional<Double> radiusKm) {
    List<LostFoundPost> posts = postRepository.findAll();

    return posts.stream()
      .filter(post -> type.map(t -> t == post.getType()).orElse(true))
      .filter(post -> status.map(s -> s == post.getStatus()).orElse(true))
      .filter(post -> filterByRadius(post, lat, lng, radiusKm))
      .collect(Collectors.toList());
  }

  public LostFoundPost getById(UUID id) {
    return postRepository.findById(id)
      .orElseThrow(() -> new IllegalArgumentException("Post not found"));
  }

  public LostFoundPost resolve(UUID id) {
    LostFoundPost post = getById(id);
    post.setStatus(PostStatus.RESOLVED);
    return postRepository.save(post);
  }

  private boolean filterByRadius(LostFoundPost post, Optional<Double> lat, Optional<Double> lng,
                                 Optional<Double> radiusKm) {
    if (lat.isEmpty() || lng.isEmpty() || radiusKm.isEmpty()) {
      return true;
    }

    if (post.getLocationLat() == null || post.getLocationLng() == null) {
      return false;
    }

    double distance = GeoUtils.distanceKm(lat.get(), lng.get(), post.getLocationLat(), post.getLocationLng());
    return distance <= radiusKm.get();
  }
}
