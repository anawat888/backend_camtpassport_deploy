package se331.camtpassport.dto;

import lombok.Data;

import java.util.Map;

@Data
public class ExamSubmitDTO {
    Map<Long, String> answers;
}
