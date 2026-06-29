package com.example.sistema_descuentos.integraciones_service.service;

import com.example.sistema_descuentos.integraciones_service.dto.UsuarioExternoDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class IntegracionExternaService {

    private final WebClient externalApiWebClient;

    public IntegracionExternaService(WebClient externalApiWebClient) {
        this.externalApiWebClient = externalApiWebClient;
    }

    public Mono<UsuarioExternoDTO> obtenerUsuarioExterno(Integer idUsuario) {
        return externalApiWebClient
                .get()
                .uri("/users/{id}", idUsuario)
                .retrieve()
                .bodyToMono(UsuarioExternoDTO.class);
    }
}
