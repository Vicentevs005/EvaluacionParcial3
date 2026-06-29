package com.example.sistema_descuentos.ubicaciones_service.service;

import com.example.sistema_descuentos.ubicaciones_service.dto.ComunaRequestDTO;
import com.example.sistema_descuentos.ubicaciones_service.dto.RegionRequestDTO;
import com.example.sistema_descuentos.ubicaciones_service.model.Comuna;
import com.example.sistema_descuentos.ubicaciones_service.model.Region;
import com.example.sistema_descuentos.ubicaciones_service.repository.ComunaRepository;
import com.example.sistema_descuentos.ubicaciones_service.repository.RegionRepository;
import net.datafaker.Faker;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UbicacionServiceTest {
    private static final Faker FAKER = new Faker(new Random(123));

    @Mock
    private RegionRepository regionRepository;

    @Mock
    private ComunaRepository comunaRepository;

    @InjectMocks
    private UbicacionService ubicacionService;

    @Test
    void crearRegion_cuandoDatosValidos_retornaRegionCreada() {
        String nombreRegion = "  " + FAKER.address().state() + "  ";
        when(regionRepository.save(any(Region.class))).thenAnswer(invocation -> {
            Region region = invocation.getArgument(0);
            region.setId(1);
            return region;
        });

        var response = ubicacionService.crearRegion(new RegionRequestDTO(nombreRegion));

        assertEquals(1, response.id());
        assertEquals(nombreRegion.trim(), response.nombre());
    }

    @Test
    void listarRegiones_retornaListaMapeada() {
        String nombreRegion = FAKER.address().state();
        Region region = buildRegion(2, nombreRegion);
        when(regionRepository.findAll()).thenReturn(List.of(region));

        var response = ubicacionService.listarRegiones();

        assertEquals(1, response.size());
        assertEquals(nombreRegion, response.getFirst().nombre());
    }

    @Test
    void obtenerRegion_cuandoExiste_retornaDto() {
        String nombreRegion = FAKER.address().state();
        when(regionRepository.findById(3)).thenReturn(Optional.of(buildRegion(3, nombreRegion)));

        var response = ubicacionService.obtenerRegion(3);

        assertEquals(3, response.id());
        assertEquals(nombreRegion, response.nombre());
    }

    @Test
    void obtenerRegion_cuandoNoExiste_lanzaExcepcion() {
        when(regionRepository.findById(99)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> ubicacionService.obtenerRegion(99)
        );
        assertEquals("Region no encontrada", ex.getMessage());
    }

    @Test
    void crearComuna_cuandoRegionExiste_retornaComunaCreada() {
        String nombreRegion = FAKER.address().state();
        String nombreComuna = "  " + FAKER.address().cityName() + "  ";
        Region region = buildRegion(1, nombreRegion);
        when(regionRepository.findById(1)).thenReturn(Optional.of(region));
        when(comunaRepository.save(any(Comuna.class))).thenAnswer(invocation -> {
            Comuna comuna = invocation.getArgument(0);
            comuna.setId(10);
            return comuna;
        });

        var response = ubicacionService.crearComuna(new ComunaRequestDTO(nombreComuna, 1));

        assertEquals(10, response.id());
        assertEquals(nombreComuna.trim(), response.nombre());
        assertEquals(1, response.idRegion());
        assertEquals(nombreRegion, response.nombreRegion());
    }

    @Test
    void crearComuna_cuandoRegionNoExiste_lanzaExcepcion() {
        when(regionRepository.findById(99)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> ubicacionService.crearComuna(new ComunaRequestDTO(FAKER.address().cityName(), 99))
        );
        assertEquals("Region no encontrada para la comuna", ex.getMessage());
    }

    @Test
    void listarComunas_retornaListaMapeada() {
        String nombreComuna = FAKER.address().cityName();
        Region region = buildRegion(1, FAKER.address().state());
        Comuna comuna = buildComuna(5, nombreComuna, region);
        when(comunaRepository.findAll()).thenReturn(List.of(comuna));

        var response = ubicacionService.listarComunas();

        assertEquals(1, response.size());
        assertEquals(nombreComuna, response.getFirst().nombre());
    }

    @Test
    void obtenerComuna_cuandoExiste_retornaDto() {
        String nombreComuna = FAKER.address().cityName();
        Region region = buildRegion(1, FAKER.address().state());
        when(comunaRepository.findById(8)).thenReturn(Optional.of(buildComuna(8, nombreComuna, region)));

        var response = ubicacionService.obtenerComuna(8);

        assertEquals(8, response.id());
        assertEquals(nombreComuna, response.nombre());
    }

    @Test
    void obtenerComuna_cuandoNoExiste_lanzaExcepcion() {

        when(comunaRepository.findById(1)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> ubicacionService.obtenerComuna(1)
        );
        assertEquals("Comuna no encontrada", ex.getMessage());
    }

    private Region buildRegion(Integer id, String nombre) {
        Region region = new Region();
        region.setId(id);
        region.setNombre(nombre);
        return region;
    }

    private Comuna buildComuna(Integer id, String nombre, Region region) {
        Comuna comuna = new Comuna();
        comuna.setId(id);
        comuna.setNombre(nombre);
        comuna.setRegion(region);
        return comuna;
    }
}
