package se331.camtpassport.dao;
import se331.camtpassport.entity.Level;

import java.util.List;
import java.util.Optional;

public interface LevelDao {
    List<Level> getLevels();

    Optional<Level> findById(Long id);
    Level save(Level level);
}
