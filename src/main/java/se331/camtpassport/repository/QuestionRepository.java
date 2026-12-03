package se331.camtpassport.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import se331.camtpassport.entity.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    
}
