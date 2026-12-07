package se331.camtpassport.service;

import se331.camtpassport.dto.ExamAttemptDTO;
import se331.camtpassport.dto.ExamQuestionDTO;
import se331.camtpassport.dto.ExamResultDTO;
import se331.camtpassport.dto.ExamSubmitDTO;
import se331.camtpassport.user.User;

import java.util.List;

public interface ExamService {
    List<ExamQuestionDTO> getExam(User principal);
    ExamResultDTO submit(User principal, ExamSubmitDTO submit);
    List<ExamAttemptDTO> getHistory(User principal);
    List<ExamAttemptDTO> getHistoryByUserId(Long userId);
}