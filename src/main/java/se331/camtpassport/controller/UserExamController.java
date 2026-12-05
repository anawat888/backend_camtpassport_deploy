package se331.camtpassport.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import se331.camtpassport.dto.ExamSubmitDTO;
import se331.camtpassport.service.ExamService;
import se331.camtpassport.user.User;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserExamController {
    private final ExamService examService;

    @GetMapping("/exam")
    public ResponseEntity<?> getExam(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(examService.getExam(user));
    }

    @PostMapping("/exam")
    public ResponseEntity<?> submit(@AuthenticationPrincipal User user, @RequestBody ExamSubmitDTO submit) {
        return ResponseEntity.ok(examService.submit(user, submit));
    }

    @GetMapping("/exam-history")
    public ResponseEntity<?> history(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(examService.getHistory(user));
    }
}