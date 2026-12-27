package br.com.genericauthenticator.user;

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

import br.com.genericauthenticator.user.dto.NewUserRequestDTO;
import br.com.genericauthenticator.user.dto.UpdateUserPasswordRequestDTO;
import br.com.genericauthenticator.user.dto.UpdateUserRequestDTO;
import br.com.genericauthenticator.user.dto.UserResponseDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;    

    @PostMapping
    public ResponseEntity<UserResponseDTO> registerUser(@RequestBody @Valid NewUserRequestDTO dto, UriComponentsBuilder uriBuilder){
        UserResponseDTO userResponseDTO = userService.registerNewUser(dto);
        URI address = uriBuilder.path("/user/{id}").buildAndExpand(userResponseDTO.getId()).toUri();
        return ResponseEntity.created(address).body(userResponseDTO);
    }

    @GetMapping
    public ResponseEntity<Page<UserResponseDTO>> searchAllUsers(@PageableDefault(size = 10) Pageable pagenation){
        Page<UserResponseDTO> users = userService.seatchAll(pagenation);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> selectById(@PathVariable @NotNull Long id){
        UserResponseDTO userResponseDTO = userService.searchById(id);
        return ResponseEntity.ok(userResponseDTO);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserResponseDTO> update(@PathVariable @NotNull Long id, @RequestBody @Valid UpdateUserRequestDTO dto){
        UserResponseDTO userResponseDTO = userService.updateUser(id, dto);
        return ResponseEntity.ok(userResponseDTO);
    }

    @PatchMapping("/{id}/password")
    public ResponseEntity<UserResponseDTO> updatePassword(@PathVariable @NotNull Long id, @RequestBody @Valid UpdateUserPasswordRequestDTO dto){
        UserResponseDTO userResponseDTO = userService.updateUserPassword(id, dto);
        return ResponseEntity.ok(userResponseDTO);
    }


}
