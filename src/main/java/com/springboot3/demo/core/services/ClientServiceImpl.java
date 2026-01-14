package com.springboot3.demo.core.services;

import com.springboot3.demo.core.dtos.ClientDTO;
import com.springboot3.demo.core.exceptions.ClientNotFoundException;
import com.springboot3.demo.core.mapper.Mapper;
import com.springboot3.demo.core.models.Client;
import com.springboot3.demo.core.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.Consumer;

@Service
public class ClientServiceImpl implements ClientService{

    private final ClientRepository clientRepository;

    private final Mapper mapper;

    public ClientServiceImpl(ClientRepository clientRepository, Mapper mapper) {
        this.clientRepository = clientRepository;
        this.mapper = mapper;
    }
    

    @Override
    public List<ClientDTO> getAll() {

        return clientRepository.findAll().stream().map(mapper::toDTO).toList();

    }

    @Override
    public void streamAll(Consumer<Client> consumer) {
        clientRepository.findAll().forEach(consumer);
    }


    @Override
    public ClientDTO getById(Long id) {

        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException(id));

        return mapper.toDTO(client);

    }

    @Override
    public ClientDTO create(Client incoming) {
        return mapper.toDTO(clientRepository.save(incoming));
    }

    @Override
    public ClientDTO update(Long id, Client incoming) {
        Client toUpdate = clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException(id));
        toUpdate.setId(incoming.getId());
        toUpdate.setName(incoming.getName());
        return mapper.toDTO(clientRepository.save(toUpdate));
    }

    @Override
    public void delete(Long id) {
        Client vanish = clientRepository.findById(id)
                .orElseThrow(() -> new ClientNotFoundException(id));
        clientRepository.delete(vanish);
    }
}
