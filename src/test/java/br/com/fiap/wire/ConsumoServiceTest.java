package br.com.fiap.wire;

import br.com.fiap.wire.entity.RegistroConsumo;
import br.com.fiap.wire.repository.RegistroConsumoRepository;
import br.com.fiap.wire.service.ConsumoService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ConsumoServiceTest {

    @Mock
    private RegistroConsumoRepository consumoRepository;

    @InjectMocks
    private ConsumoService consumoService;

    @Test
    void shouldReturnListOfConsumosWhenDataExists() {
        // arrange
        RegistroConsumo consumo1 = new RegistroConsumo();
        consumo1.setId(1L);
        consumo1.setConsumo_kw(150.5);

        RegistroConsumo consumo2 = new RegistroConsumo();
        consumo2.setId(2L);
        consumo2.setConsumo_kw(200.0);

        List<RegistroConsumo> listaDeConsumos = Arrays.asList(consumo1, consumo2);

        // simula o repositório retornando a lista de consumos
        when(consumoRepository.findAll()).thenReturn(listaDeConsumos);

        // act
        List<RegistroConsumo> resultado = consumoService.getAllConsumos();

        // assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals(150.5, resultado.get(0).getConsumo_kw());
        assertEquals(200.0, resultado.get(1).getConsumo_kw());
    }

    @Test
    void shouldReturnEmptyListWhenNoDataExists() {
        // arrange
        // simula o repositório retornando uma lista vazia
        when(consumoRepository.findAll()).thenReturn(Collections.emptyList());

        // act
        List<RegistroConsumo> resultado = consumoService.getAllConsumos();

        // assert
        assertNotNull(resultado);
        assertEquals(0, resultado.size());
    }
}
