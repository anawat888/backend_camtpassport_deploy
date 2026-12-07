package se331.camtpassport.entity;

import jakarta.persistence.*;
import lombok.*;
import se331.camtpassport.user.User;

import java.time.LocalDateTime;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Exclude
    Long id;

    @ManyToOne
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    User user;

    @ManyToOne
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    Level level;
    Integer score;
    Boolean passed;
    LocalDateTime attemptedAt;
}