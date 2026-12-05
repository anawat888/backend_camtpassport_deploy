package se331.camtpassport.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import se331.camtpassport.dao.LevelDao;
import se331.camtpassport.dao.UserDao;
import se331.camtpassport.dto.UserUpdateRequest;
import se331.camtpassport.entity.Level;
import se331.camtpassport.user.User;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    final UserDao userDao;
    final LevelDao levelDao;

    @Override
    public User getUser(Long id) {
        return userDao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    @Override
    @Transactional
    public User updateProfile(Long id, UserUpdateRequest request) {
        User user = getUser(id);
        if (!user.getEmail().equals(request.getEmail()) && userDao.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This email is already registered");
        }
        user.setName(request.getName());
        user.setSurname(request.getSurname());
        user.setEmail(request.getEmail());
        user.setProvince(request.getProvince());
        user.setImage(request.getImage());
        return userDao.save(user);
    }

    @Override
    public List<Level> getBadges(Long id) {
        Level userLevel = getUser(id).getLevel();
        if (userLevel == null) {
            return List.of();
        }
        Long currentLevelId = userLevel.getId();
        return levelDao.getLevels().stream()
                .filter(level -> level.getId() <= currentLevelId)
                .toList();
    }

    @Override 
    public Page<User> getUsers(String search, String province, Long levelId, Pageable pageable) {
        return userDao.getUsers(search, province, levelId, pageable);
    }

    @Override
    @Transactional
    public User updateUser(Long id, User user){
        User output = userDao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        output.setName(user.getName());
        output.setSurname(user.getSurname());
        output.setEmail(user.getEmail());
        output.setProvince(user.getProvince());

        if (user.getLevel() == null || user.getLevel().getId()==null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Level is required");
        }


        Level level = levelDao.findById( user.getLevel().getId() ).orElseThrow( () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Level not found") );
        output.setLevel( level );

        return userDao.save(output);
    }

    @Override
    @Transactional
    public User updateStatus(Long id, Boolean active){
        User output = userDao.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        output.setActive(active);

        return userDao.save(output);
    }
}
