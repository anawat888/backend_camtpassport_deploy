package se331.camtpassport.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class LevelServiceItemDTO {
    Long id;
    String name;
    String description;

}
