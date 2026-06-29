package com.example.sistema_descuentos.descuentos_service.client;

import com.example.sistema_descuentos.descuentos_service.client.dto.ComunaClientDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ubicaciones-service")
public interface UbicacionesClient {

    @GetMapping("/internal/v1/ubicaciones/comunas/{id}")
    ComunaClientDTO obtenerComuna(@PathVariable("id") Integer id);
}
