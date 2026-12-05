package se331.camtpassport.service;

import se331.camtpassport.dto.UserUpdateRequest;
import se331.camtpassport.entity.Level;
import se331.camtpassport.user.User;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    User getUser(Long id);
    User updateProfile(Long id, UserUpdateRequest request);
    List<Level> getBadges(Long id);
    Page<User> getUsers(String search, String province, Long levelId, Pageable pageable);
    User updateUser(Long id, User user);
    User updateStatus(Long id, Boolean active);
}
