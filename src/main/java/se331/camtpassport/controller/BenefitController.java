package se331.camtpassport.controller;

import lombok.RequiredArgsConstructor;
import se331.camtpassport.entity.Benefit;
import se331.camtpassport.service.BenefitService;
import se331.camtpassport.util.LevelMapper;
import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequiredArgsConstructor
public class BenefitController {
    final BenefitService benefitService;

    @PostMapping("/admin/levels/{id}/benefits")
    ResponseEntity<?> addBenefit(@RequestBody Benefit benefit, @PathVariable("id") Long id){
        Benefit output = benefitService.save(id, benefit);
        return ResponseEntity.ok(LevelMapper.INSTANCE.getLevelBenefitDTO(output));
    }

    @PutMapping("/admin/benefits/{id}")
    ResponseEntity<?> updateBenefit(@RequestBody Benefit benefit, @PathVariable("id") Long id){
        Benefit output = benefitService.update(id, benefit);
        return ResponseEntity.ok(LevelMapper.INSTANCE.getLevelBenefitDTO(output));
    }

    @DeleteMapping("/admin/benefits/{id}")
    ResponseEntity<?> deleteBenefit(@PathVariable("id") Long id){
        benefitService.delete(id);
        return ResponseEntity.ok("Benefit deleted successfully");
    }
}
