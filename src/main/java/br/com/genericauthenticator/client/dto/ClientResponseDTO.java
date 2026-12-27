package br.com.genericauthenticator.client.dto;

import java.time.LocalDateTime;

import br.com.genericauthenticator.client.ClientStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClientResponseDTO {
    private Long id;
    private String clientName;
    private String name;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private ClientStatus clientStatus;

}
