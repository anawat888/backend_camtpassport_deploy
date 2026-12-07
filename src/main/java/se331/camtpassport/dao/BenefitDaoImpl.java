package se331.camtpassport.dao;

import lombok.RequiredArgsConstructor;
import se331.camtpassport.entity.Benefit;
import se331.camtpassport.repository.BenefitRepository;

import org.springframework.stereotype.Repository;
import java.util.Optional;




@Repository
@RequiredArgsConstructor
public class BenefitDaoImpl implements BenefitDao{
    final BenefitRepository benefitRepository;

    @Override 
    public Benefit save(Benefit benefit){
         return benefitRepository.save(benefit);
    }

    @Override 
    public Optional<Benefit> findById(Long id){
        return benefitRepository.findById(id);
    
    }

    @Override
    public void delete(Benefit benefit){
        benefitRepository.delete(benefit);
    }
}
