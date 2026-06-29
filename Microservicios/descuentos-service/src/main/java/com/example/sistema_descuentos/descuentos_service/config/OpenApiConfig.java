package com.example.sistema_descuentos.descuentos_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI descuentosOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Descuentos Service API")
                        .version("v1")
                        .description("API para crear, listar y aplicar descuentos."));
    }
}
