package se331.camtpassport.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LevelRefDTO {
    Long id;
    String name;
}