package se331.camtpassport.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import se331.camtpassport.service.ExamService;

@RestController
@RequiredArgsConstructor
public class AdminExamHistoryController {
    private final ExamService examService;

    // ประวัติสอบของ user คนหนึ่ง สำหรับแท็บ level + exam history ฝั่ง admin
    @GetMapping("/admin/users/{id}/exam-history")
    public ResponseEntity<?> getUserHistory(@PathVariable("id") Long id) {
        return ResponseEntity.ok(examService.getHistoryByUserId(id));
    }
}