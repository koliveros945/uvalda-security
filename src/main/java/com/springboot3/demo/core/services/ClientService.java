package com.springboot3.demo.core.services;

import com.springboot3.demo.core.dtos.ClientDTO;
import com.springboot3.demo.core.models.Client;

import java.util.List;
import java.util.function.Consumer;

public interface ClientService {

    List<ClientDTO> getAll();

    void streamAll(Consumer<Client> consumer);

    ClientDTO getById(Long id);

    ClientDTO create(Client incoming);

    ClientDTO update(Long id, Client incoming);

    void delete(Long id);
}
