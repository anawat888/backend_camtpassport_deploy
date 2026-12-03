package se331.camtpassport.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import se331.camtpassport.service.LevelService;
import se331.camtpassport.util.LevelMapper;

@RestController
@RequiredArgsConstructor
public class LevelController {
    final LevelService levelService;

    @GetMapping("/admin/levels")
    ResponseEntity<?> getLevels() {
        return ResponseEntity.ok(LevelMapper.INSTANCE.getLevelDTO(levelService.getLevels()));
    }
}
