package se331.camtpassport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se331.camtpassport.entity.ElearningContent;
import java.util.List;

public interface ElearningContentRepository extends JpaRepository<ElearningContent, Long> {
    List<ElearningContent> findByLevel_IdOrderById(Long levelId);
}