package se331.camtpassport.service;

import se331.camtpassport.dto.LevelUpdateRequestDTO;
import se331.camtpassport.entity.Level;
import se331.camtpassport.user.User;

import java.util.List;

public interface LevelService {
    List<Level> getLevels();

    Level getLevel(Long id);

    Level save(Level level);

    Level update(Long id, LevelUpdateRequestDTO req);

    Level getCurrentLevel(User principal);
}