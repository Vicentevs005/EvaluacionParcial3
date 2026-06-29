package com.example.sistema_descuentos.ubicaciones_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI ubicacionesOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Ubicaciones Service API")
                        .version("v1")
                        .description("API para gestionar regiones y comunas."));
    }
}
