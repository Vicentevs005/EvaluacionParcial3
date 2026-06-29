package com.example.sistema_descuentos.ubicaciones_service.service;

import com.example.sistema_descuentos.ubicaciones_service.dto.ComunaRequestDTO;
import com.example.sistema_descuentos.ubicaciones_service.dto.ComunaResponseDTO;
import com.example.sistema_descuentos.ubicaciones_service.dto.RegionRequestDTO;
import com.example.sistema_descuentos.ubicaciones_service.dto.RegionResponseDTO;
import com.example.sistema_descuentos.ubicaciones_service.model.Comuna;
import com.example.sistema_descuentos.ubicaciones_service.model.Region;
import com.example.sistema_descuentos.ubicaciones_service.repository.ComunaRepository;
import com.example.sistema_descuentos.ubicaciones_service.repository.RegionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UbicacionService {

    private final RegionRepository regionRepository;
    private final ComunaRepository comunaRepository;

    public UbicacionService(RegionRepository regionRepository, ComunaRepository comunaRepository) {
        this.regionRepository = regionRepository;
        this.comunaRepository = comunaRepository;
    }

    public RegionResponseDTO crearRegion(RegionRequestDTO request) {
        Region region = new Region();
        region.setNombre(request.nombre().trim());
        return toRegionDto(regionRepository.save(region));
    }

    public List<RegionResponseDTO> listarRegiones() {
        return regionRepository.findAll().stream().map(this::toRegionDto).toList();
    }

    public RegionResponseDTO obtenerRegion(Integer id) {
        Region region = regionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Region no encontrada"));
        return toRegionDto(region);
    }

    public ComunaResponseDTO crearComuna(ComunaRequestDTO request) {
        Region region = regionRepository.findById(request.idRegion())
                .orElseThrow(() -> new IllegalArgumentException("Region no encontrada para la comuna"));
        Comuna comuna = new Comuna();
        comuna.setNombre(request.nombre().trim());
        comuna.setRegion(region);
        return toComunaDto(comunaRepository.save(comuna));
    }

    public List<ComunaResponseDTO> listarComunas() {
        return comunaRepository.findAll().stream().map(this::toComunaDto).toList();
    }

    public ComunaResponseDTO obtenerComuna(Integer id) {
        Comuna comuna = comunaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Comuna no encontrada"));
        return toComunaDto(comuna);
    }

    private RegionResponseDTO toRegionDto(Region region) {
        return new RegionResponseDTO(region.getId(), region.getNombre());
    }

    private ComunaResponseDTO toComunaDto(Comuna comuna) {
        return new ComunaResponseDTO(
                comuna.getId(),
                comuna.getNombre(),
                comuna.getRegion().getId(),
                comuna.getRegion().getNombre()
        );
    }
}
