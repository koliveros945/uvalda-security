package com.springboot3.demo.core.mapper;

import com.springboot3.demo.core.dtos.ClientDTO;
import com.springboot3.demo.core.models.Client;

public interface Mapper {

    ClientDTO toDTO(Client client);
}
