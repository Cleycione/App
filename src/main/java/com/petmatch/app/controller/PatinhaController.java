package com.petmatch.app.controller;

import com.petmatch.app.domain.PatinhaTransaction;
import com.petmatch.app.domain.User;
import com.petmatch.app.service.CurrentUserService;
import com.petmatch.app.service.PatinhaService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/patinhas")
public class PatinhaController {
  private final PatinhaService patinhaService;
  private final CurrentUserService currentUserService;

  public PatinhaController(PatinhaService patinhaService, CurrentUserService currentUserService) {
    this.patinhaService = patinhaService;
    this.currentUserService = currentUserService;
  }

  @GetMapping
  public ResponseEntity<List<PatinhaTransaction>> list() {
    User user = currentUserService.getCurrentUser();
    return ResponseEntity.ok(patinhaService.list(user));
  }

  @PostMapping("/earn")
  public ResponseEntity<PatinhaTransaction> earn(@RequestParam int amount, @RequestParam String description) {
    User user = currentUserService.getCurrentUser();
    return ResponseEntity.ok(patinhaService.earn(user, amount, description));
  }

  @PostMapping("/redeem")
  public ResponseEntity<PatinhaTransaction> redeem(@RequestParam int amount, @RequestParam String description) {
    User user = currentUserService.getCurrentUser();
    return ResponseEntity.ok(patinhaService.redeem(user, amount, description));
  }
}
