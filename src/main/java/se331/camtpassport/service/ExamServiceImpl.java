package se331.camtpassport.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import se331.camtpassport.dto.*;
import se331.camtpassport.entity.ExamAttempt;
import se331.camtpassport.entity.Level;
import se331.camtpassport.entity.Question;
import se331.camtpassport.repository.*;
import se331.camtpassport.user.User;
import se331.camtpassport.user.UserRepository;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ExamServiceImpl implements ExamService {
    private final QuestionRepository questionRepository;
    private final LevelRepository levelRepository;
    private final UserRepository userRepository;
    private final ExamAttemptRepository examAttemptRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ExamQuestionDTO> getExam(User principal) {
        User user = loadUser(principal);
        List<Question> questions = new ArrayList<>(
                questionRepository.findByLevel_IdOrderById(user.getLevel().getId()));
        if (questions.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No exam questions for your level");
        }
        Collections.shuffle(questions);
        return questions.stream()
                .map(q -> ExamQuestionDTO.builder()
                        .id(q.getId())
                        .question(q.getQuestion())
                        .choices(new ArrayList<>(q.getChoices()))
                        .build())
                .toList();
    }

    @Override
    @Transactional
    public ExamResultDTO submit(User principal, ExamSubmitDTO submit) {
        User user = loadUser(principal);
        Level level = user.getLevel();
        List<Question> questions = questionRepository.findByLevel_IdOrderById(level.getId());
        Map<Long, String> answers = submit.getAnswers();

        if (questions.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No exam questions for your level");
        }
        if (answers == null || !questions.stream().allMatch(q -> answers.containsKey(q.getId()))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Please answer all questions");
        }

        long correct = questions.stream()
                .filter(q -> q.getCorrectAnswer().equals(answers.get(q.getId())))
                .count();
        int score = (int) Math.round(correct * 100.0 / questions.size());
        int passScore = level.getPassScore();
        boolean passed = score >= passScore;

        examAttemptRepository.save(ExamAttempt.builder()
                .user(user).level(level).score(score).passed(passed)
                .attemptedAt(LocalDateTime.now()).build());

        boolean upgraded = false;
        if (passed) {
            Optional<Level> next = levelRepository
                    .findFirstByLevelNumberGreaterThanOrderByLevelNumberAsc(level.getLevelNumber());
            if (next.isPresent()) {
                user.setLevel(next.get());
                userRepository.save(user);
                upgraded = true;
            }
        }
        return ExamResultDTO.builder()
                .score(score).passed(passed).passScore(passScore)
                .levelUpgraded(upgraded).currentLevelId(user.getLevel().getId())
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ExamAttemptDTO> getHistory(User principal) {
        return examAttemptRepository.findByUser_IdOrderByAttemptedAtDesc(principal.getId()).stream()
                .map(this::toAttemptDTO)
                .toList();
    }

    // ฝั่ง admin: ดูประวัติสอบของ user คนใดก็ได้ ถ้าไม่มี user ตอบ 404
    @Override
    @Transactional(readOnly = true)
    public List<ExamAttemptDTO> getHistoryByUserId(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "The given id is not found");
        }
        return examAttemptRepository.findByUser_IdOrderByAttemptedAtDesc(userId).stream()
                .map(this::toAttemptDTO)
                .toList();
    }

    private ExamAttemptDTO toAttemptDTO(ExamAttempt a) {
        return ExamAttemptDTO.builder()
                .id(a.getId())
                .level(LevelRefDTO.builder().id(a.getLevel().getId()).name(a.getLevel().getName()).build())
                .score(a.getScore())
                .passed(a.getPassed())
                .attemptedAt(a.getAttemptedAt())
                .build();
    }

    private User loadUser(User principal) {
        User user = userRepository.findById(principal.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found"));
        if (user.getLevel() == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "This account has no level");
        }
        return user;
    }
}