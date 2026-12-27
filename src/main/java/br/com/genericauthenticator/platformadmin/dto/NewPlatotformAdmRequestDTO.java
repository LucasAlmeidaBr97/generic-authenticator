package br.com.genericauthenticator.platformadmin.dto;

import br.com.genericauthenticator.platformadmin.PlatformAdminRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NewPlatotformAdmRequestDTO { // DTO de criação de novo usuário PlatformAdmin
    @NotBlank(message = "O username é obrigatório")
    private String username;

    @NotBlank(message = "O e-mail é obrigatório")
    @Email(message = "Formato de e-mail inválido")
    private String email;

    @NotBlank(message = "A senha é obrigatória")
    @Size(min = 8, message = "A senha deve ter no mínimo 8 caracteres")
    private String passwordHash;

    @NotNull(message = "O perfil (role) é obrigatório")
    private PlatformAdminRole role;

}
