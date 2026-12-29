package br.com.genericauthenticator.user;

import java.time.LocalDateTime;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.genericauthenticator.client.Client;
import br.com.genericauthenticator.client.ClientService;
import br.com.genericauthenticator.infraestructure.BusinessRuleException;
import br.com.genericauthenticator.user.dto.NewUserRequestDTO;
import br.com.genericauthenticator.user.dto.UpdateUserPasswordRequestDTO;
import br.com.genericauthenticator.user.dto.UpdateUserRequestDTO;
import br.com.genericauthenticator.user.dto.UserResponseDTO;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final ModelMapper modelMapper;

    private final ClientService clientService;

    @Transactional
    public UserResponseDTO registerNewUser(NewUserRequestDTO dto) {
        Client client = clientService.getValidClientOrThrow(dto.getClientId());
        validateUniqueUser(dto, client);
        User newUser = modelMapper.map(dto, User.class);
        newUser.setClient(client);
        User savedUser = userRepository.save(newUser);
        return modelMapper.map(savedUser, UserResponseDTO.class);
    }

    public Page<UserResponseDTO> seatchAll(Pageable pagenation) {
        return userRepository.findAll(pagenation)
                .map(u -> modelMapper.map(u, UserResponseDTO.class));
    }

    public UserResponseDTO searchById(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        return modelMapper.map(user, UserResponseDTO.class);
    }

    @Transactional
    public UserResponseDTO updateUser(Long id, UpdateUserRequestDTO dto) {
        User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        user.setUpdatedAt(LocalDateTime.now());
        modelMapper.map(dto, user);
        return modelMapper.map(user, UserResponseDTO.class);
    }

    @Transactional
    public UserResponseDTO updateUserPassword(Long id, UpdateUserPasswordRequestDTO dto) {
        User user = userRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        user.setUpdatedAt(LocalDateTime.now());
        modelMapper.map(dto, user);
        return modelMapper.map(user, UserResponseDTO.class);
    }

    public void validateUniqueUser(NewUserRequestDTO dto, Client client) {
        if (userRepository.existsByUsernameAndClient(dto.getUsername(), client)) {
            throw new BusinessRuleException("Este username já está em uso.");
        }
        if (userRepository.existsByEmailAndClient(dto.getEmail(), client)) {
            throw new BusinessRuleException("Este email já está em uso.");
        }
    }

}