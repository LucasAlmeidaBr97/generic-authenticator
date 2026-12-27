package br.com.genericauthenticator.user.dto;

import br.com.genericauthenticator.user.UserStatus;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateUserRequestDTO {

    @Size(min = 8, max = 50, message = "O username deve ter entre 8 e 50 caracteres")
    private String username;

    @Email(message = "Formato de e-mail inválido")
    private String email;

    private Boolean emailVerified;
    private UserStatus userStatus;

    @AssertTrue(message = "Pelo menos um campo deve ser informado para atualização")
    public boolean isAnyFieldPresent() {
        return userStatus != null
                || emailVerified != null
                || username != null
                || email != null;
    }
}
