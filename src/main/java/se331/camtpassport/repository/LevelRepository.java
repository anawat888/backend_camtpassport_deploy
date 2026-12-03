package se331.camtpassport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se331.camtpassport.entity.Level;

public interface LevelRepository extends JpaRepository<Level, Long>{
    
}
