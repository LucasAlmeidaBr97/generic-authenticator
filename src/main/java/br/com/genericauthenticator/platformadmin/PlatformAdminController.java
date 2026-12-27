package br.com.genericauthenticator.platformadmin;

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

import br.com.genericauthenticator.platformadmin.dto.NewPlatotformAdmRequestDTO;
import br.com.genericauthenticator.platformadmin.dto.PlatformAdmResponseDTO;
import br.com.genericauthenticator.platformadmin.dto.UpdatePasswordPlaftormAdmDTO;
import br.com.genericauthenticator.platformadmin.dto.UpdatePlatformAdmDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/platform-admin")
@RequiredArgsConstructor
public class PlatformAdminController {

    private final PlatformAdminService platformAdminService;

    @PostMapping
    public ResponseEntity<PlatformAdmResponseDTO> register(@RequestBody @Valid NewPlatotformAdmRequestDTO dto,
            UriComponentsBuilder uriBuilder) {
        PlatformAdmResponseDTO responseDTO = platformAdminService.registerNewPlatformAdmin(dto);
        URI address = uriBuilder.path("/platform-admin/{id}").buildAndExpand(responseDTO.getId()).toUri();
        return ResponseEntity.created(address).body(responseDTO);
    }

    @GetMapping
    public ResponseEntity<Page<PlatformAdmResponseDTO>> searchAllPlatformAdmin(
            @PageableDefault(size = 10) Pageable pagenation) {
            Page<PlatformAdmResponseDTO> admins = platformAdminService.searchAll(pagenation);
        return ResponseEntity.ok(admins);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlatformAdmResponseDTO> selectById(@PathVariable @NotNull Long id){
        PlatformAdmResponseDTO responseDTO = platformAdminService.getById(id);
        return ResponseEntity.ok(responseDTO);
    }

    @PatchMapping("/{id}") //Ajustar autorização 
    public ResponseEntity<PlatformAdmResponseDTO> update(@PathVariable @NotNull Long id, @RequestBody @Valid UpdatePlatformAdmDTO dto){
        PlatformAdmResponseDTO updatedAdmin = platformAdminService.updateAdmin(id, dto);
        return ResponseEntity.ok(updatedAdmin);
    }

    @PatchMapping("/{id}/password")
    public ResponseEntity<PlatformAdmResponseDTO> updatePassword(@PathVariable @NotNull Long id, @RequestBody @Valid UpdatePasswordPlaftormAdmDTO dto){
        PlatformAdmResponseDTO updatedAdmin = platformAdminService.updatePasswordAdmin(id, dto);
        return ResponseEntity.ok(updatedAdmin);
    }

}
