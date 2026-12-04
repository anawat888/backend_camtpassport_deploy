package se331.camtpassport.service;

import se331.camtpassport.dto.QuestionDTO;
import se331.camtpassport.dto.QuestionRequestDTO;

import java.util.List;

public interface QuestionService {
    List<QuestionDTO> list(Long levelId);
    QuestionDTO create(QuestionRequestDTO req);
    QuestionDTO update(Long id, QuestionRequestDTO req);
    void delete(Long id);
}