package br.com.genericauthenticator.user.dto;

import java.time.LocalDateTime;

import br.com.genericauthenticator.user.UserStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDTO {
    private Long id;
    private String username;
    private String email;
    private LocalDateTime updatedAt;
    private boolean emailVerified;
    private UserStatus userStatus;
}
