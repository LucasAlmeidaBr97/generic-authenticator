package br.com.genericauthenticator.platformadmin;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.genericauthenticator.infraestructure.BusinessRuleException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlatformAdminService {

    private final PlatformRepository platformRepository;

    private final ModelMapper modelMapper;

    @Transactional
    public CreateResponseDTO registerNewPlatformAdmin(CreateRequestDTO dto) {
        if (platformRepository.existsByUsername(dto.getUsername())) {
            throw new BusinessRuleException("Este nome de usuário já está em uso.");
        }

        if (platformRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessRuleException("Este e-mail já está cadastrado.");
        }

        PlatformAdmin platformAdmin = modelMapper.map(dto, PlatformAdmin.class);
        platformRepository.save(platformAdmin);
        return modelMapper.map(platformAdmin, CreateResponseDTO.class);
    }

   
}
