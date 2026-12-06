package se331.camtpassport.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import lombok.RequiredArgsConstructor;
import se331.camtpassport.dao.LevelDao;
import se331.camtpassport.dto.LevelUpdateRequestDTO;
import se331.camtpassport.entity.Level;
import se331.camtpassport.user.User;
import se331.camtpassport.user.UserRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LevelServiceImpl implements LevelService{
    final LevelDao levelDao;
    final UserRepository userRepository;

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
        Integer passScore = level.getPassScore();
        if (passScore == null || passScore < 1 || passScore > 100) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pass score must be between 1 and 100");
        }
        return levelDao.save(level);
    }

    @Override
    @Transactional
    public Level update(Long id, LevelUpdateRequestDTO req){
        Level level = getLevel(id);
        if (level == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "The given id is not found");
        }
        level.setName(req.getName());
        level.setDescription(req.getDescription());
        level.setPassScore(req.getPassScore());
        return save(level);
    }

    // level ปัจจุบันของ user ที่ login (โหลด user ใหม่จาก DB เพื่อให้ level ตรงหลังสอบผ่าน)
    @Override
    public Level getCurrentLevel(User principal){
        User user = userRepository.findById(principal.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found"));
        if (user.getLevel() == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "This account has no level");
        }
        return user.getLevel();
    }
}