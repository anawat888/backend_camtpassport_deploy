package se331.camtpassport.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import se331.camtpassport.service.LevelService;
import se331.camtpassport.util.LevelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;
import se331.camtpassport.entity.*;
import se331.camtpassport.dto.LevelUpdateRequestDTO;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import jakarta.validation.Valid;


@RestController
@RequiredArgsConstructor
public class LevelController {
    final LevelService levelService;

    @GetMapping("/admin/levels")
    ResponseEntity<?> getLevels() {
        return ResponseEntity.ok(LevelMapper.INSTANCE.getLevelDTO(levelService.getLevels()));
    }

    @GetMapping("/admin/levels/{id}")
    ResponseEntity<?> getLevel(@PathVariable("id") Long id){
        Level output = levelService.getLevel(id);
        if (output != null){
            return ResponseEntity.ok(LevelMapper.INSTANCE.getLevelDTO(output));
        }else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "The given id is not found");
        }
    }

    @PutMapping("/admin/levels/{id}")
    ResponseEntity<?> updateLevel(@PathVariable("id") Long id,
                                  @Valid @RequestBody LevelUpdateRequestDTO req){
        return ResponseEntity.ok(LevelMapper.INSTANCE.getLevelDTO(levelService.update(id, req)));
    }
}
