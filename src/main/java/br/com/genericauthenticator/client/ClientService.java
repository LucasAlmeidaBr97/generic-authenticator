package br.com.genericauthenticator.client;

import java.time.LocalDateTime;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.genericauthenticator.client.dto.ClientCreateRequestDTO;
import br.com.genericauthenticator.client.dto.ClientResponseDTO;
import br.com.genericauthenticator.client.dto.ClientUpdateRequestDTO;
import br.com.genericauthenticator.infraestructure.BusinessRuleException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    private final ModelMapper modelMapper;

    @Transactional
    public ClientResponseDTO registerNewClient(ClientCreateRequestDTO dto) {
        if (clientRepository.existsByName(dto.getName())) {
            throw new BusinessRuleException("Este nome de cliente já está em uso.");
        }
        Client client = modelMapper.map(dto, Client.class);
        clientRepository.save(client);
        return modelMapper.map(client, ClientResponseDTO.class);
    }

    public Page<ClientResponseDTO> searchAll(Pageable pagination) {
        return clientRepository.findAll(pagination)
                .map(c -> modelMapper.map(c, ClientResponseDTO.class));
    }

    public ClientResponseDTO getById(Long id) {
        Client client = clientRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        return modelMapper.map(client, ClientResponseDTO.class);
    }

    @Transactional
    public ClientResponseDTO updatedClient(Long id, ClientUpdateRequestDTO dto) {
        Client client = clientRepository.findById(id).orElseThrow(() -> new EntityNotFoundException());
        client.setUpdatedAt(LocalDateTime.now());
        modelMapper.map(dto, client);
        return modelMapper.map(client, ClientResponseDTO.class);
    }

    public Client getValidClientOrThrow(Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new BusinessRuleException("Cliente não encontrado."));

        if (client.getClientStatus() != ClientStatus.ACTIVE) {
            throw new BusinessRuleException("O cliente informado está inativo ou bloqueado.");
        }
        return client;
    }

}