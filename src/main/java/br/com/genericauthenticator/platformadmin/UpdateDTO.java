package br.com.genericauthenticator.platformadmin;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateDTO {
    @NotNull(message = "O perfil (role) é obrigatório")
    private PlatformAdminRole role;
    @NotNull(message = "O status do perfil é obrigatório")
    private Status platformAdminStatus;
}
