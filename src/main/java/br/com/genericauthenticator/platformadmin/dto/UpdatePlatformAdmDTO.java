package br.com.genericauthenticator.platformadmin.dto;

import br.com.genericauthenticator.platformadmin.PlatformAdminRole;
import br.com.genericauthenticator.platformadmin.Status;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdatePlatformAdmDTO {

    @Size(min = 8, max = 50, message = "O username deve ter entre 8 e 50 caracteres")
    private String username;

    @Email(message = "Formato de e-mail inválido")
    private String email;
    private PlatformAdminRole role;
    private Status platformAdminStatus;

    @AssertTrue(message = "Pelo menos um campo deve ser informado para atualização")
    public boolean isAnyFieldPresent() {
        return role != null
                || platformAdminStatus != null
                || username != null
                || email != null;
    }
}
