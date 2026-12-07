package se331.camtpassport.entity;
import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Exclude
    Long id;
    String question;
    String correctAnswer;
    
    @ManyToOne
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    Level level;

    @ElementCollection
    @OrderColumn
    @Builder.Default
    List<String> choices = new ArrayList<>();
}
