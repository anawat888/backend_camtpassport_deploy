package se331.camtpassport.dao;

import se331.camtpassport.user.User;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserDao {
    Optional<User> findById(Long id);
    User save(User user);
    boolean existsByEmail(String email);
    Page<User> getUsers(String search, String province, Long levelId, Pageable pageable);
}
