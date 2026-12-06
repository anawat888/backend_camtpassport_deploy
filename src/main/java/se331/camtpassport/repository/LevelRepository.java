package se331.camtpassport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se331.camtpassport.entity.Level;

import java.util.Optional;

public interface LevelRepository extends JpaRepository<Level, Long>{
    Optional<Level> findFirstByLevelNumberGreaterThanOrderByLevelNumberAsc(Integer levelNumber); // Next level
}
