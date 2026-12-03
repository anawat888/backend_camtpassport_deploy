package se331.camtpassport.entity;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LevelDTO {
    Long id;
    String name;
    String description;
    Integer passScore;
    @Builder.Default
    List<LevelBenefitDTO> benefits = new ArrayList<>();

    @Builder.Default
    List<LevelServiceItemDTO> serviceItems = new ArrayList<>();

}
