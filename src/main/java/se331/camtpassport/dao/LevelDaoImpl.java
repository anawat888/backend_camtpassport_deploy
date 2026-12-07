package se331.camtpassport.dao;

import lombok.RequiredArgsConstructor;
import se331.camtpassport.entity.Level;
import se331.camtpassport.repository.LevelRepository;

import org.springframework.stereotype.Repository;
import java.util.Optional;

import java.util.List;


@Repository
@RequiredArgsConstructor
public class LevelDaoImpl implements LevelDao{
    final LevelRepository levelRepository;

    @Override 
    public List<Level> getLevels(){
        return levelRepository.findAll();
    }

    @Override 
    public Optional<Level> findById(Long id){
        return levelRepository.findById(id);
    }
    @Override 
    public Level save(Level level){
        return levelRepository.save(level);
    }
}
