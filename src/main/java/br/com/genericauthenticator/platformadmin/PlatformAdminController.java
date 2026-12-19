package br.com.genericauthenticator.platformadmin;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/platform-admin")
@RequiredArgsConstructor
public class PlatformAdminController {

    private final PlatformAdminService platformAdminService;

    @PostMapping
    public ResponseEntity<CreateResponseDTO> register(@RequestBody @Valid CreateRequestDTO dto, UriComponentsBuilder uriBuilder){
        CreateResponseDTO createResponseDTO = platformAdminService.registerNewPlatformAdmin(dto);
        URI address = uriBuilder.path("/platform-admin/{id}").buildAndExpand(createResponseDTO.getId()).toUri();
        return ResponseEntity.created(address).body(createResponseDTO);
    }

    

}
