package se331.camtpassport.service;

import se331.camtpassport.dto.LevelUpdateRequestDTO;
import se331.camtpassport.entity.Level;

import java.util.List;
import java.util.*;

public interface LevelService {
    List<Level> getLevels();

    Level getLevel(Long id);

    Level save(Level level);

    Level update(Long id, LevelUpdateRequestDTO req);
}
