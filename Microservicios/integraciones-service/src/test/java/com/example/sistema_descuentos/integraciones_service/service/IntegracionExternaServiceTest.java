package com.example.sistema_descuentos.integraciones_service.service;

import com.example.sistema_descuentos.integraciones_service.dto.UsuarioExternoDTO;
import net.datafaker.Faker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.Random;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class IntegracionExternaServiceTest {
    private static final Faker FAKER = new Faker(new Random(123));

    @Mock
    private WebClient externalApiWebClient;

    @Mock
    private WebClient.RequestHeadersUriSpec requestHeadersUriSpec;

    @Mock
    private WebClient.RequestHeadersSpec requestHeadersSpec;

    @Mock
    private WebClient.ResponseSpec responseSpec;

    private IntegracionExternaService integracionExternaService;

    @BeforeEach
    void setUp() {
        integracionExternaService = new IntegracionExternaService(externalApiWebClient);
    }

    @Test
    void obtenerUsuarioExterno_cuandoApiResponde_retornaUsuario() {
        String nombre = FAKER.name().fullName();
        String email = FAKER.internet().emailAddress();
        UsuarioExternoDTO dto = new UsuarioExternoDTO(1, nombre, email);
        when(externalApiWebClient.get()).thenReturn(requestHeadersUriSpec);
        when(requestHeadersUriSpec.uri(eq("/users/{id}"), eq(1))).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(UsuarioExternoDTO.class)).thenReturn(Mono.just(dto));

        StepVerifier.create(integracionExternaService.obtenerUsuarioExterno(1))
                .expectNextMatches(usuario ->
                        usuario.id().equals(1)
                                && usuario.name().equals(nombre)
                                && usuario.email().equals(email))
                .verifyComplete();
    }

    @Test
    void obtenerUsuarioExterno_cuandoApiFalla_propagaError() {
        when(externalApiWebClient.get()).thenReturn(requestHeadersUriSpec);
        when(requestHeadersUriSpec.uri(eq("/users/{id}"), eq(99))).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(UsuarioExternoDTO.class))
                .thenReturn(Mono.error(new RuntimeException("Servicio externo no disponible")));

        StepVerifier.create(integracionExternaService.obtenerUsuarioExterno(99))
                .expectErrorMatches(error -> error.getMessage().equals("Servicio externo no disponible"))
                .verify();
    }
}
