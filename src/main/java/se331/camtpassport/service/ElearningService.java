package se331.camtpassport.service;

import se331.camtpassport.dto.ElearningContentDTO;
import se331.camtpassport.user.User;

import java.util.List;

public interface ElearningService {
    List<ElearningContentDTO> getContentForUser(User principal);
}