package se331.camtpassport.dao;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import se331.camtpassport.user.User;
import se331.camtpassport.user.UserRepository;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
@RequiredArgsConstructor
public class UserDaoImpl implements UserDao {
    final UserRepository userRepository;

    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
    @Override
    public Page<User> getUsers(String search, String province, Long levelId, Pageable pageable) {
        if (levelId == null) {
            return userRepository.findByNameIgnoreCaseContainingAndProvinceIgnoreCaseContainingAndLevelIsNotNullOrSurnameIgnoreCaseContainingAndProvinceIgnoreCaseContainingAndLevelIsNotNullOrderById(
                    search, province, search, province, pageable);
        }else{
            return userRepository.findByNameIgnoreCaseContainingAndProvinceIgnoreCaseContainingAndLevel_IdOrSurnameIgnoreCaseContainingAndProvinceIgnoreCaseContainingAndLevel_IdOrderById(
                search, province, levelId, search, province, levelId, pageable);
        }
        
    }
}
