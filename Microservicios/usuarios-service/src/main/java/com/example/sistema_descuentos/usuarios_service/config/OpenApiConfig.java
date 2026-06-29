package com.example.sistema_descuentos.usuarios_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI usuariosOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Usuarios Service API")
                        .version("v1")
                        .description("API para administrar usuarios y niveles del sistema de descuentos."));
    }
}
