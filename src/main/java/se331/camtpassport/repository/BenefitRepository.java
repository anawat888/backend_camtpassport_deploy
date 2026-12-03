package se331.camtpassport.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import se331.camtpassport.entity.Benefit;

public interface BenefitRepository extends JpaRepository<Benefit, Long> {
    
}
