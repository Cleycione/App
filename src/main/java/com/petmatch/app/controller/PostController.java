package com.petmatch.app.controller;

import com.petmatch.app.domain.LostFoundPost;
import com.petmatch.app.domain.NotificationType;
import com.petmatch.app.domain.PostStatus;
import com.petmatch.app.domain.PostType;
import com.petmatch.app.domain.User;
import com.petmatch.app.dto.CreatePostRequest;
import com.petmatch.app.dto.PostResponse;
import com.petmatch.app.service.CurrentUserService;
import com.petmatch.app.service.NotificationService;
import com.petmatch.app.service.PostService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/posts")
public class PostController {
  private final PostService postService;
  private final CurrentUserService currentUserService;
  private final NotificationService notificationService;

  public PostController(PostService postService,
                        CurrentUserService currentUserService,
                        NotificationService notificationService) {
    this.postService = postService;
    this.currentUserService = currentUserService;
    this.notificationService = notificationService;
  }

  @PostMapping
  public ResponseEntity<PostResponse> create(@Valid @RequestBody CreatePostRequest request) {
    User user = currentUserService.getCurrentUser();
    LostFoundPost post = postService.create(user, request);
    return ResponseEntity.ok(toResponse(post));
  }

  @GetMapping
  public ResponseEntity<List<PostResponse>> list(
    @RequestParam Optional<PostType> type,
    @RequestParam Optional<PostStatus> status,
    @RequestParam Optional<Double> lat,
    @RequestParam Optional<Double> lng,
    @RequestParam Optional<Double> radiusKm
  ) {
    List<PostResponse> posts = postService.list(type, status, lat, lng, radiusKm)
      .stream()
      .map(this::toResponse)
      .collect(Collectors.toList());
    return ResponseEntity.ok(posts);
  }

  @GetMapping("/{id}")
  public ResponseEntity<PostResponse> get(@PathVariable UUID id) {
    return ResponseEntity.ok(toResponse(postService.getById(id)));
  }

  @PostMapping("/{id}/resolve")
  public ResponseEntity<PostResponse> resolve(@PathVariable UUID id) {
    return ResponseEntity.ok(toResponse(postService.resolve(id)));
  }

  @PostMapping("/{id}/claim")
  public ResponseEntity<Void> claimOwner(@PathVariable UUID id) {
    User claimant = currentUserService.getCurrentUser();
    LostFoundPost post = postService.getById(id);
    User owner = post.getCreatedBy();

    if (!owner.getId().equals(claimant.getId())) {
      notificationService.create(owner, NotificationType.ALERT,
        "Owner claim", claimant.getName() + " claims to be the owner of " + post.getPetName(), null);
    }

    return ResponseEntity.accepted().build();
  }

  private PostResponse toResponse(LostFoundPost post) {
    return new PostResponse(
      post.getId(),
      post.getType(),
      post.getStatus(),
      post.getPetName(),
      post.getDescription(),
      post.getContactVisibility(),
      post.getContactPhone(),
      post.getContactEmail(),
      post.getPhotoUrl(),
      post.getLocationLat(),
      post.getLocationLng(),
      post.getCreatedAt(),
      post.getCreatedBy().getId()
    );
  }
}
