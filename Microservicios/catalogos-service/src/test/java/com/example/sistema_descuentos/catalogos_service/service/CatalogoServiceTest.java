package com.example.sistema_descuentos.catalogos_service.service;

import com.example.sistema_descuentos.catalogos_service.dto.FranquiciaRequestDTO;
import com.example.sistema_descuentos.catalogos_service.dto.TipoDescuentoRequestDTO;
import com.example.sistema_descuentos.catalogos_service.model.Franquicia;
import com.example.sistema_descuentos.catalogos_service.model.TipoDescuento;
import com.example.sistema_descuentos.catalogos_service.repository.FranquiciaRepository;
import com.example.sistema_descuentos.catalogos_service.repository.TipoDescuentoRepository;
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
class CatalogoServiceTest {
    private static final Faker FAKER = new Faker(new Random(123));

    @Mock
    private FranquiciaRepository franquiciaRepository;

    @Mock
    private TipoDescuentoRepository tipoDescuentoRepository;

    @InjectMocks
    private CatalogoService catalogoService;

    @Test
    void crearFranquicia_cuandoDatosValidos_retornaFranquiciaCreada() {
        String nombreEmpresa = "  " + FAKER.company().name() + "  ";
        when(franquiciaRepository.save(any(Franquicia.class))).thenAnswer(invocation -> {
            Franquicia franquicia = invocation.getArgument(0);
            franquicia.setId(1);
            return franquicia;
        });

        var response = catalogoService.crearFranquicia(new FranquiciaRequestDTO(nombreEmpresa));

        assertEquals(1, response.id());
        assertEquals(nombreEmpresa.trim(), response.nombreEmpresa());
    }

    @Test
    void listarFranquicias_retornaListaMapeada() {
        String nombreEmpresa = FAKER.company().name();
        Franquicia franquicia = new Franquicia();
        franquicia.setId(2);
        franquicia.setNombreEmpresa(nombreEmpresa);
        when(franquiciaRepository.findAll()).thenReturn(List.of(franquicia));

        var response = catalogoService.listarFranquicias();

        assertEquals(1, response.size());
        assertEquals(nombreEmpresa, response.getFirst().nombreEmpresa());
    }

    @Test
    void obtenerFranquicia_cuandoExiste_retornaDto() {
        String nombreEmpresa = FAKER.company().name();
        Franquicia franquicia = new Franquicia();
        franquicia.setId(3);
        franquicia.setNombreEmpresa(nombreEmpresa);
        when(franquiciaRepository.findById(3)).thenReturn(Optional.of(franquicia));

        var response = catalogoService.obtenerFranquicia(3);

        assertEquals(3, response.id());
        assertEquals(nombreEmpresa, response.nombreEmpresa());
    }

    @Test
    void obtenerFranquicia_cuandoNoExiste_lanzaExcepcion() {
        when(franquiciaRepository.findById(99)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> catalogoService.obtenerFranquicia(99)
        );
        assertEquals("Franquicia no encontrada", ex.getMessage());
    }

    @Test
    void crearTipo_cuandoDatosValidos_retornaTipoCreado() {
        String tipoNombre = "  " + FAKER.commerce().promotionCode() + "  ";
        when(tipoDescuentoRepository.save(any(TipoDescuento.class))).thenAnswer(invocation -> {
            TipoDescuento tipo = invocation.getArgument(0);
            tipo.setId(5);
            return tipo;
        });

        var response = catalogoService.crearTipo(new TipoDescuentoRequestDTO(tipoNombre));

        assertEquals(5, response.id());
        assertEquals(tipoNombre.trim(), response.tipo());
    }

    @Test
    void listarTipos_retornaListaMapeada() {
        String tipoNombre = FAKER.commerce().department();
        TipoDescuento tipo = new TipoDescuento();
        tipo.setId(1);
        tipo.setTipo(tipoNombre);
        when(tipoDescuentoRepository.findAll()).thenReturn(List.of(tipo));

        var response = catalogoService.listarTipos();

        assertEquals(1, response.size());
        assertEquals(tipoNombre, response.getFirst().tipo());
    }

    @Test
    void obtenerTipo_cuandoExiste_retornaDto() {
        String tipoNombre = FAKER.commerce().material();
        TipoDescuento tipo = new TipoDescuento();
        tipo.setId(7);
        tipo.setTipo(tipoNombre);
        when(tipoDescuentoRepository.findById(7)).thenReturn(Optional.of(tipo));

        var response = catalogoService.obtenerTipo(7);

        assertEquals(7, response.id());
        assertEquals(tipoNombre, response.tipo());
    }

    @Test
    void obtenerTipo_cuandoNoExiste_lanzaExcepcion() {
        when(tipoDescuentoRepository.findById(1)).thenReturn(Optional.empty());

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> catalogoService.obtenerTipo(1)
        );
        assertEquals("Tipo de descuento no encontrado", ex.getMessage());
    }
}
