package com.example.sistema_descuentos.descuentos_service.client;

import com.example.sistema_descuentos.descuentos_service.client.dto.CatalogoClientDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "catalogos-service")
public interface CatalogosClient {

    @GetMapping("/internal/v1/catalogos/franquicias/{id}")
    CatalogoClientDTO obtenerFranquicia(@PathVariable("id") Integer id);

    @GetMapping("/internal/v1/catalogos/tipos-descuento/{id}")
    CatalogoClientDTO obtenerTipoDescuento(@PathVariable("id") Integer id);
}
