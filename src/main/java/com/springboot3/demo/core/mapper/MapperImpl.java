package com.springboot3.demo.core.mapper;

import com.springboot3.demo.core.dtos.ClientDTO;
import com.springboot3.demo.core.models.Client;
import org.springframework.stereotype.Service;

@Service
public class MapperImpl implements Mapper{

    @Override
    public ClientDTO toDTO(Client client) {
        return new ClientDTO(client.getId(), client.getName());
    }
}
