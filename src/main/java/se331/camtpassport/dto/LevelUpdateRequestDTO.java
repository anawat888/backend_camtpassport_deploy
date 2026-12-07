package se331.camtpassport.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LevelUpdateRequestDTO {
    @NotBlank
    String name;

    String description;

    @NotNull
    @Min(1)
    @Max(100)
    Integer passScore;
}