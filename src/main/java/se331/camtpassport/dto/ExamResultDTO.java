package se331.camtpassport.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamResultDTO {
    int score;
    boolean passed;
    int passScore;
    boolean levelUpgraded;
    Long currentLevelId;
}
