package se331.camtpassport.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import se331.camtpassport.entity.ServiceItem;

public interface ServiceItemRepository extends JpaRepository<ServiceItem, Long> {
    
}
