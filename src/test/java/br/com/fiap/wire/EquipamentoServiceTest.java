package br.com.fiap.wire;

import br.com.fiap.wire.entity.Equipamento;
import br.com.fiap.wire.repository.EquipamentoRepository;
import br.com.fiap.wire.service.EquipamentoService;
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
class EquipamentoServiceTest {

    @Mock
    private EquipamentoRepository equipamentoRepository;

    @InjectMocks
    private EquipamentoService equipamentoService;

    @Test
    void shouldReturnListOfEquipamentosWhenDataExists() {

        // arrange
        Equipamento eq1 = new Equipamento();
        eq1.setId(1L);
        eq1.setNome("sensor de temperatura");

        Equipamento eq2 = new Equipamento();
        eq2.setId(2L);
        eq2.setNome("medidor de consumo");

        List<Equipamento> listaDeEquipamentos = Arrays.asList(eq1, eq2);

        // simula o repositório retornando a lista de equipamentos
        when(equipamentoRepository.findAll()).thenReturn(listaDeEquipamentos);

        // act
        List<Equipamento> resultado = equipamentoService.getAllEquipamentos();

        // assert
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("sensor de temperatura", resultado.get(0).getNome());
        assertEquals("medidor de consumo", resultado.get(1).getNome());
    }

    @Test
    void shouldReturnEmptyListWhenNoDataExists() {

        // arrange
        // simula o repositório retornando uma lista vazia
        when(equipamentoRepository.findAll()).thenReturn(Collections.emptyList());

        // act
        List<Equipamento> resultado = equipamentoService.getAllEquipamentos();

        // assert
        assertNotNull(resultado);
        assertEquals(0, resultado.size());
    }
}
