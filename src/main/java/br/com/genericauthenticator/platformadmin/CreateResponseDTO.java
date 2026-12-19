package br.com.genericauthenticator.platformadmin;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateResponseDTO {
    private Long id;
    private String username;
    private String email;
    private LocalDateTime createdAt;
    private Status platformAdminStatus;
    private PlatformAdminRole role;
}
