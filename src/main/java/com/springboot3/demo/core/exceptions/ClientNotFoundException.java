package com.springboot3.demo.core.exceptions;


public class ClientNotFoundException extends RuntimeException {
    public ClientNotFoundException(Long id) {
        super("Client with ID " + id + " not found");
    }
}
