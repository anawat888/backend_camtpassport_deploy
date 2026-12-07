package se331.camtpassport.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import se331.camtpassport.dto.ElearningContentDTO;
import se331.camtpassport.service.ElearningService;
import se331.camtpassport.user.User;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserElearningController {
    private final ElearningService elearningService;

    @GetMapping("/elearning")
    public ResponseEntity<List<ElearningContentDTO>> getElearning(@AuthenticationPrincipal User principal) {
        return ResponseEntity.ok(elearningService.getContentForUser(principal));
    }
}