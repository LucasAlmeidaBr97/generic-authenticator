package br.com.genericauthenticator.client.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientCreateRequestDTO {
    @NotBlank(message = "O id do cliente é obrigatório")
    private String clientName;
    @NotBlank(message = "O nome é obrigatório")
    private String name;
    @NotBlank(message = "A descrição é obrigatória")
    private String description;
}
