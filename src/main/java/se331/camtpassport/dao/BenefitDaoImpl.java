package se331.camtpassport.dao;

import lombok.RequiredArgsConstructor;
import se331.camtpassport.entity.Benefit;
import se331.camtpassport.repository.BenefitRepository;

import org.springframework.stereotype.Repository;




@Repository
@RequiredArgsConstructor
public class BenefitDaoImpl implements BenefitDao{
    final BenefitRepository benefitRepository;

    @Override 
    public Benefit save(Benefit benefit){
         return benefitRepository.save(benefit);
    }
}
