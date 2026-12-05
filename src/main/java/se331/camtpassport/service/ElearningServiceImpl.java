package se331.camtpassport.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import se331.camtpassport.dto.ElearningContentDTO;
import se331.camtpassport.repository.ElearningContentRepository;
import se331.camtpassport.user.User;
import se331.camtpassport.user.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ElearningServiceImpl implements ElearningService {
    private final ElearningContentRepository elearningContentRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ElearningContentDTO> getContentForUser(User principal) {
        User user = userRepository.findById(principal.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found"));
        if (user.getLevel() == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "This account has no level");
        }
        return elearningContentRepository.findByLevel_IdOrderById(user.getLevel().getId()).stream()
                .map(c -> ElearningContentDTO.builder()
                        .id(c.getId())
                        .title(c.getTitle())
                        .description(c.getDescription())
                        .videoUrl(c.getVideoUrl())
                        .build())
                .toList();
    }
}