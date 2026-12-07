package se331.camtpassport.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import se331.camtpassport.entity.Question;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByLevel_IdOrderById(Long levelId);
}
