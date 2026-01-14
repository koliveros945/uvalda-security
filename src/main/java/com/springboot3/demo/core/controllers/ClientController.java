package com.springboot3.demo.core.controllers;

import com.springboot3.demo.core.dtos.ClientDTO;
import com.springboot3.demo.core.models.Client;
import com.springboot3.demo.core.services.ClientService;
import lombok.extern.slf4j.Slf4j;

import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyEmitter;

import java.net.URI;
import java.util.concurrent.Executor;

@Slf4j
@RestController
@RequestMapping("/api/v1/clients")
public class ClientController {


    private final ClientService clientService;

    public ClientController(ClientService clientService){
        this.clientService = clientService;
    }

    @Bean
    public Executor streamExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(4);
        executor.setMaxPoolSize(8);
        executor.setQueueCapacity(50);
        executor.setThreadNamePrefix("stream-pool-");
        executor.initialize();
        return executor;
    }

    @GetMapping(produces = MediaType.APPLICATION_NDJSON_VALUE)
    ResponseBodyEmitter getAll(){
        ResponseBodyEmitter emitter = new ResponseBodyEmitter();

        this.streamExecutor().execute(() -> {
            try {
                clientService.streamAll(client -> {
                    try {
                        emitter.send(client, MediaType.APPLICATION_JSON);
                    } catch (Exception ignored) {}
                });
                emitter.complete();
            } catch (Exception ex) {
                emitter.completeWithError(ex);
            }
        });

        log.info("[ClientController] Fetching all clients");
        return emitter;

    }

    @GetMapping("/{id}")
    ResponseEntity<ClientDTO> detail(@PathVariable Long id){
        log.info("[ClientController] Fetching client id={}", id);
        return ResponseEntity.ok()
                .header("Cache-Control", "max-age=60, public")
                .header("Connection", "keep-alive")
                .header("X-Response-Time", System.currentTimeMillis() + "")
                .body(clientService.getById(id));
    }

    @PostMapping
    ResponseEntity<ClientDTO> create(@RequestBody Client incoming){
        log.info("[ClientController] Creating client");

        ClientDTO created = clientService.create(incoming);

        return ResponseEntity
                .created(URI.create("/api/v1/clients" + created.id()))
                .header("Cache-Control", "max-age=60, public")
                .header("Connection", "keep-alive")
                .header("X-Response-Time", System.currentTimeMillis() + "")
                .body(created);
    }

    @PutMapping("/{id}")
    ResponseEntity<ClientDTO> update(@RequestBody Client incoming, @PathVariable Long id){
        log.info("[ClientController] Updating client id={}", id);

        return ResponseEntity.ok()
                .header("Cache-Control", "max-age=60, public")
                .header("Connection", "keep-alive")
                .header("X-Response-Time", System.currentTimeMillis() + "")
                .body(clientService.update(id, incoming));
    }
}
