package br.com.genericauthenticator.platformadmin;


import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.genericauthenticator.infraestructure.BusinessRuleException;
import br.com.genericauthenticator.platformadmin.dto.NewPlatotformAdmRequestDTO;
import br.com.genericauthenticator.platformadmin.dto.PlatformAdmResponseDTO;
import br.com.genericauthenticator.platformadmin.dto.UpdatePasswordPlaftormAdmDTO;
import br.com.genericauthenticator.platformadmin.dto.UpdatePlatformAdmDTO;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlatformAdminService {

    private final PlatformRepository platformRepository;

    private final ModelMapper modelMapper;

    @Transactional
    public PlatformAdmResponseDTO registerNewPlatformAdmin(NewPlatotformAdmRequestDTO dto) {
        if (platformRepository.existsByUsername(dto.getUsername())) {
            throw new BusinessRuleException("Este nome de usuário já está em uso.");
        }

        if (platformRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessRuleException("Este e-mail já está cadastrado.");
        }

        PlatformAdmin platformAdmin = modelMapper.map(dto, PlatformAdmin.class);
        platformRepository.save(platformAdmin);
        return modelMapper.map(platformAdmin, PlatformAdmResponseDTO.class);
    }

    public Page<PlatformAdmResponseDTO> searchAll(Pageable pagination) {
        return platformRepository.findAll(pagination)
                .map(a -> modelMapper.map(a, PlatformAdmResponseDTO.class));
    }

    public PlatformAdmResponseDTO getById(Long id) {
        PlatformAdmin platformAdmin = platformRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        return modelMapper.map(platformAdmin, PlatformAdmResponseDTO.class);
    }

    @Transactional
    public PlatformAdmResponseDTO updateAdmin(Long id, UpdatePlatformAdmDTO dto) {
        PlatformAdmin platformAdmin = platformRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        modelMapper.map(dto, platformAdmin);
        return modelMapper.map(platformAdmin, PlatformAdmResponseDTO.class);
    }

    @Transactional
    public PlatformAdmResponseDTO updatePasswordAdmin(Long id, UpdatePasswordPlaftormAdmDTO dto) {
        PlatformAdmin platformAdmin = platformRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        modelMapper.map(dto, platformAdmin);
        return modelMapper.map(platformAdmin, PlatformAdmResponseDTO.class);
    }
}
