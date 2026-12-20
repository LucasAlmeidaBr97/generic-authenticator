package br.com.genericauthenticator.platformadmin;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.genericauthenticator.infraestructure.BusinessRuleException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlatformAdminService {

    private final PlatformRepository platformRepository;

    private final ModelMapper modelMapper;

    @Transactional
    public ResponseDTO registerNewPlatformAdmin(CreateRequestDTO dto) {
        if (platformRepository.existsByUsername(dto.getUsername())) {
            throw new BusinessRuleException("Este nome de usuário já está em uso.");
        }

        if (platformRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessRuleException("Este e-mail já está cadastrado.");
        }

        PlatformAdmin platformAdmin = modelMapper.map(dto, PlatformAdmin.class);
        platformRepository.save(platformAdmin);
        return modelMapper.map(platformAdmin, ResponseDTO.class);
    }

    public Page<ResponseDTO> searchAll(Pageable pagination) {
        return platformRepository.findAll(pagination)
            .map(a -> modelMapper.map(a, ResponseDTO.class));
    }

    public ResponseDTO getById(Long id) {
        PlatformAdmin platformAdmin = platformRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        return modelMapper.map(platformAdmin, ResponseDTO.class);
    }

    @Transactional
    public ResponseDTO updateAdmin(Long id, UpdateDTO dto) {
        PlatformAdmin platformAdmin = platformRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        modelMapper.map(dto, platformAdmin);
        return modelMapper.map(platformAdmin, ResponseDTO.class);
    }
}
