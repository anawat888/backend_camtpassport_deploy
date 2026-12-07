package se331.camtpassport.service;

import se331.camtpassport.entity.Benefit;

public interface BenefitService {

    Benefit save(Long levelId, Benefit benefit);
    Benefit update(Long id, Benefit benefit);
    void delete(Long id);
} 
