package se331.camtpassport.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import se331.camtpassport.dto.UserDTO;
import se331.camtpassport.dto.UserUpdateRequest;
import se331.camtpassport.service.UserService;
import se331.camtpassport.user.User;
import se331.camtpassport.util.UserMapper;

@RestController
@RequestMapping("/api/v1/user/profile")
@RequiredArgsConstructor
public class UserController {
    final UserService userService;

    @GetMapping
    public ResponseEntity<UserDTO> getProfile(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(UserMapper.INSTANCE.getUserDto(userService.getUser(user.getId())));
    }

    @PutMapping
    public ResponseEntity<UserDTO> updateProfile(@AuthenticationPrincipal User user,
                                                 @Valid @RequestBody UserUpdateRequest request) {
        return ResponseEntity.ok(UserMapper.INSTANCE.getUserDto(userService.updateProfile(user.getId(), request)));
    }
}
