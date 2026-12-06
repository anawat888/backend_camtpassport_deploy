package se331.camtpassport.service;

import se331.camtpassport.dto.UserUpdateRequest;
import se331.camtpassport.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    User getUser(Long id);
    User updateProfile(Long id, UserUpdateRequest request);
    Page<User> getUsers(String search, String province, Long levelId, Pageable pageable);
    User updateUser(Long id, User user);
    User updateStatus(Long id, Boolean active);
}
