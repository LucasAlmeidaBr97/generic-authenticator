package br.com.genericauthenticator.platformadmin.dto;

import java.time.LocalDateTime;

import br.com.genericauthenticator.platformadmin.PlatformAdminRole;
import br.com.genericauthenticator.platformadmin.Status;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PlatformAdmResponseDTO {
    private Long id;
    private String username;
    private String email;
    private LocalDateTime createdAt;
    private Status platformAdminStatus;
    private PlatformAdminRole role;
}
