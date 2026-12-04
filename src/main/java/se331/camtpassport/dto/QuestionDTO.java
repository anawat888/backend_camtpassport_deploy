package se331.camtpassport.dto;

import lombok.*;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionDTO {
    Long id;
    String question;
    List<String> choices;
    String correctAnswer;
    LevelRefDTO level;
}