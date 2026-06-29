package com.example.sistema_descuentos.catalogos_service.service;

import com.example.sistema_descuentos.catalogos_service.dto.FranquiciaRequestDTO;
import com.example.sistema_descuentos.catalogos_service.dto.FranquiciaResponseDTO;
import com.example.sistema_descuentos.catalogos_service.dto.TipoDescuentoRequestDTO;
import com.example.sistema_descuentos.catalogos_service.dto.TipoDescuentoResponseDTO;
import com.example.sistema_descuentos.catalogos_service.model.Franquicia;
import com.example.sistema_descuentos.catalogos_service.model.TipoDescuento;
import com.example.sistema_descuentos.catalogos_service.repository.FranquiciaRepository;
import com.example.sistema_descuentos.catalogos_service.repository.TipoDescuentoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogoService {

    private final FranquiciaRepository franquiciaRepository;
    private final TipoDescuentoRepository tipoDescuentoRepository;

    public CatalogoService(FranquiciaRepository franquiciaRepository, TipoDescuentoRepository tipoDescuentoRepository) {
        this.franquiciaRepository = franquiciaRepository;
        this.tipoDescuentoRepository = tipoDescuentoRepository;
    }

    public FranquiciaResponseDTO crearFranquicia(FranquiciaRequestDTO request) {
        Franquicia franquicia = new Franquicia();
        franquicia.setNombreEmpresa(request.nombreEmpresa().trim());
        return toFranquiciaDto(franquiciaRepository.save(franquicia));
    }

    public List<FranquiciaResponseDTO> listarFranquicias() {
        return franquiciaRepository.findAll().stream().map(this::toFranquiciaDto).toList();
    }

    public FranquiciaResponseDTO obtenerFranquicia(Integer id) {
        Franquicia franquicia = franquiciaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Franquicia no encontrada"));
        return toFranquiciaDto(franquicia);
    }

    public TipoDescuentoResponseDTO crearTipo(TipoDescuentoRequestDTO request) {
        TipoDescuento tipo = new TipoDescuento();
        tipo.setTipo(request.tipo().trim());
        return toTipoDto(tipoDescuentoRepository.save(tipo));
    }

    public List<TipoDescuentoResponseDTO> listarTipos() {
        return tipoDescuentoRepository.findAll().stream().map(this::toTipoDto).toList();
    }

    public TipoDescuentoResponseDTO obtenerTipo(Integer id) {
        TipoDescuento tipo = tipoDescuentoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tipo de descuento no encontrado"));
        return toTipoDto(tipo);
    }

    private FranquiciaResponseDTO toFranquiciaDto(Franquicia franquicia) {
        return new FranquiciaResponseDTO(franquicia.getId(), franquicia.getNombreEmpresa());
    }

    private TipoDescuentoResponseDTO toTipoDto(TipoDescuento tipoDescuento) {
        return new TipoDescuentoResponseDTO(tipoDescuento.getId(), tipoDescuento.getTipo());
    }
}
