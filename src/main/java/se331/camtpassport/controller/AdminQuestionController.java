package se331.camtpassport.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import se331.camtpassport.dto.QuestionRequestDTO;
import se331.camtpassport.service.QuestionService;

@RestController
@RequestMapping("/api/v1/admin/questions")
@RequiredArgsConstructor
public class AdminQuestionController {
    private final QuestionService questionService;

    @GetMapping
    public ResponseEntity<?> list(@RequestParam(required = false) Long levelId) {
        return ResponseEntity.ok(questionService.list(levelId));
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody QuestionRequestDTO req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(questionService.create(req));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody QuestionRequestDTO req) {
        return ResponseEntity.ok(questionService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        questionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}