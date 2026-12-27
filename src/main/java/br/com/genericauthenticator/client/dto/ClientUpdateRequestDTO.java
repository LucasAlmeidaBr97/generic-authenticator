package br.com.genericauthenticator.client.dto;

import br.com.genericauthenticator.client.ClientStatus;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientUpdateRequestDTO {
    @Size(min = 8, max = 25, message = "O id do cliente deve ter pelo menos entre 8 a 30 caracteres")
    private String clientName;

    @Size(min = 8, max = 50, message = "O Nome deve ter pelo menos entre 8 a 50 caracteres")
    private String name;

    @Size(min = 30, max = 150, message = "O Nome deve ter pelo menos entre 30 a 150 caracteres")
    private String description;

    private ClientStatus clientStatus;

    @AssertTrue(message = "Pelo menos um campo deve ser informado para atualização")
    public boolean isAnyFieldPresent() {
        return clientStatus != null
                || clientName != null
                || name != null
                || description != null;
    }

}