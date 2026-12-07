package se331.camtpassport.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import se331.camtpassport.service.LevelService;
import se331.camtpassport.user.User;
import se331.camtpassport.util.LevelMapper;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserLevelController {
    private final LevelService levelService;

    // level ปัจจุบันของ user ที่ login พร้อม benefits และ services
    @GetMapping("/level")
    public ResponseEntity<?> getMyLevel(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(LevelMapper.INSTANCE.getLevelDTO(levelService.getCurrentLevel(user)));
    }
}