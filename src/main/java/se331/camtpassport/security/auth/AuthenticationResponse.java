package se331.camtpassport.security.auth;

import lombok.*;
import se331.camtpassport.dto.UserDTO;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthenticationResponse {
    String token;
    UserDTO user;
}
