package se331.camtpassport.service;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import se331.camtpassport.dao.LevelDao;
import se331.camtpassport.entity.Level;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LevelServiceImpl implements LevelService{
    final LevelDao levelDao;

    @Override 
    public List<Level> getLevels(){
        return levelDao.getLevels();
    }

    @Override 
    public Level getLevel(Long id){
        return levelDao.findById(id).orElse(null);
    }

    @Override 
    public Level save(Level level){
        
        return levelDao.save(level);
    }
}

