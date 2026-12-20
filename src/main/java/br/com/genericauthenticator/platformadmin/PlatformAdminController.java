package br.com.genericauthenticator.platformadmin;

import java.net.URI;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/platform-admin")
@RequiredArgsConstructor
public class PlatformAdminController {

    private final PlatformAdminService platformAdminService;

    @PostMapping
    public ResponseEntity<ResponseDTO> register(@RequestBody @Valid CreateRequestDTO dto,
            UriComponentsBuilder uriBuilder) {
        ResponseDTO responseDTO = platformAdminService.registerNewPlatformAdmin(dto);
        URI address = uriBuilder.path("/platform-admin/{id}").buildAndExpand(responseDTO.getId()).toUri();
        return ResponseEntity.created(address).body(responseDTO);
    }

    @GetMapping
    public ResponseEntity<Page<ResponseDTO>> searchAllPlatformAdmin(
            @PageableDefault(size = 10) Pageable pagenation) {
            Page<ResponseDTO> admins = platformAdminService.searchAll(pagenation);
        return ResponseEntity.ok(admins);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO> selectById(@PathVariable @NotNull Long id){
        ResponseDTO responseDTO = platformAdminService.getById(id);
        return ResponseEntity.ok(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseDTO> update(@PathVariable @NotNull Long id, @RequestBody @Valid UpdateDTO dto){
        ResponseDTO updatedAdmin = platformAdminService.updateAdmin(id, dto);
        return ResponseEntity.ok(updatedAdmin);
    }
}
