package se331.camtpassport.dao;

import se331.camtpassport.entity.Benefit;
import java.util.Optional;



public interface BenefitDao {
    
    Benefit save(Benefit benefit);
    Optional<Benefit> findById(Long id);
    void delete(Benefit benefit);

}