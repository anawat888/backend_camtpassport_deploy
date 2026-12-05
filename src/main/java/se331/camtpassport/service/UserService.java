package se331.camtpassport.service;

import se331.camtpassport.dto.UserUpdateRequest;
import se331.camtpassport.entity.Level;
import se331.camtpassport.user.User;
import java.util.List;

public interface UserService {
    User getUser(Long id);
    User updateProfile(Long id, UserUpdateRequest request);
    List<Level> getBadges(Long id);
}
