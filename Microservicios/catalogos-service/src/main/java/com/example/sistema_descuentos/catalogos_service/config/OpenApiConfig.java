package com.example.sistema_descuentos.catalogos_service.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    OpenAPI catalogosOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Catalogos Service API")
                        .version("v1")
                        .description("API para administrar franquicias y tipos de descuento."));
    }
}
