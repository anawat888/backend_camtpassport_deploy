package se331.camtpassport.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import se331.camtpassport.dto.LevelRefDTO;
import se331.camtpassport.dto.QuestionDTO;
import se331.camtpassport.dto.QuestionRequestDTO;
import se331.camtpassport.entity.Level;
import se331.camtpassport.entity.Question;
import se331.camtpassport.repository.LevelRepository;
import se331.camtpassport.repository.QuestionRepository;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {
    private final QuestionRepository questionRepository;
    private final LevelRepository levelRepository;

    @Override
    @Transactional(readOnly = true)
    public List<QuestionDTO> list(Long levelId) {
        List<Question> items = levelId == null
                ? questionRepository.findAll()
                : questionRepository.findByLevel_IdOrderById(levelId);
        return items.stream().map(this::toDto).toList();
    }

    @Override
    @Transactional
    public QuestionDTO create(QuestionRequestDTO req) {
        Question q = new Question();
        apply(q, req);
        return toDto(questionRepository.save(q));
    }

    @Override
    @Transactional
    public QuestionDTO update(Long id, QuestionRequestDTO req) {
        Question q = questionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found"));
        apply(q, req);
        return toDto(questionRepository.save(q));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!questionRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Question not found");
        }
        questionRepository.deleteById(id);
    }

    private void apply(Question q, QuestionRequestDTO req) {
        if (new HashSet<>(req.getChoices()).size() != req.getChoices().size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Choices must be different");
        }
        if (!req.getChoices().contains(req.getCorrectAnswer())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The correct answer must be one of the choices");
        }
        Level level = levelRepository.findById(req.getLevelId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Level not found"));
        q.setQuestion(req.getQuestion());
        q.setChoices(new ArrayList<>(req.getChoices()));
        q.setCorrectAnswer(req.getCorrectAnswer());
        q.setLevel(level);
    }

    private QuestionDTO toDto(Question q) {
        return QuestionDTO.builder()
                .id(q.getId())
                .question(q.getQuestion())
                .choices(new ArrayList<>(q.getChoices()))
                .correctAnswer(q.getCorrectAnswer())
                .level(LevelRefDTO.builder().id(q.getLevel().getId()).name(q.getLevel().getName()).build())
                .build();
    }
}