package se331.camtpassport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se331.camtpassport.entity.ExamAttempt;
import java.util.List;

public interface ExamAttemptRepository extends JpaRepository<ExamAttempt, Long> {
    List<ExamAttempt> findByUser_IdOrderByAttemptedAtDesc(Long userId);
}