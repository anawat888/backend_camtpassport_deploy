package se331.camtpassport.dao;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import se331.camtpassport.user.User;
import se331.camtpassport.user.UserRepository;
import java.util.Optional;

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
}
