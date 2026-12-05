package se331.camtpassport.dao;

import se331.camtpassport.user.User;
import java.util.Optional;

public interface UserDao {
    Optional<User> findById(Long id);
    User save(User user);
    boolean existsByEmail(String email);
}
