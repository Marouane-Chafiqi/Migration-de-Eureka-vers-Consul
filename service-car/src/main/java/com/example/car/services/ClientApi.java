package com.example.car.services;

import com.example.car.entities.Client;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class ClientApi {
    private final WebClient.Builder builder;

    public ClientApi(WebClient.Builder builder) {
        this.builder = builder;
    }

    public Client findClientById(Long id) {
        // "service-client" = nom du service enregistré dans Consul
        return builder.build()
                .get()
                .uri("http://service-client/api/clients/" + id)
                .retrieve()
                .bodyToMono(Client.class)
                .block();
    }
}
