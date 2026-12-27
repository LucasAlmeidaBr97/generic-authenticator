package br.com.genericauthenticator.client;

import java.net.URI;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import br.com.genericauthenticator.client.dto.ClientCreateRequestDTO;
import br.com.genericauthenticator.client.dto.ClientResponseDTO;
import br.com.genericauthenticator.client.dto.ClientUpdateRequestDTO;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/client-consumer")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @PostMapping
    public ResponseEntity<ClientResponseDTO> registerClient(@RequestBody ClientCreateRequestDTO dto, UriComponentsBuilder uriBuilder) {
        ClientResponseDTO cResponseDTO = clientService.registerNewClient(dto);
        URI address = uriBuilder.path("/client-consumer/{id}").buildAndExpand(cResponseDTO.getId()).toUri();
        return ResponseEntity.created(address).body(cResponseDTO);
    }

    @GetMapping
    public ResponseEntity<Page<ClientResponseDTO>> searchAllClients(@PageableDefault(size = 10) Pageable pagination) {
        Page<ClientResponseDTO> clients = clientService.searchAll(pagination);
        return ResponseEntity.ok(clients);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientResponseDTO> searchById(@PathVariable @NotNull Long id) {
        ClientResponseDTO cResponseDTO = clientService.getById(id);
        return ResponseEntity.ok(cResponseDTO);
    }

    @PatchMapping("{id}")
    public ResponseEntity<ClientResponseDTO> update(@PathVariable @NotNull Long id,
            @RequestBody @NotNull ClientUpdateRequestDTO dto) {
        ClientResponseDTO updatedClient = clientService.updatedClient(id, dto);
        return ResponseEntity.ok(updatedClient);
    }
}
