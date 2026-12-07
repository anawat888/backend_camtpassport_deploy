package se331.camtpassport.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.util.List;

@Data
public class QuestionRequestDTO {
    @NotBlank(message = "The question is required")
    String question;
    @NotNull @Size(min = 2, message = "At least 2 choices")
    List<String> choices;
    @NotBlank(message = "The correct answer is required")
    String correctAnswer;
    @NotNull(message = "The level is required")
    Long levelId;
}