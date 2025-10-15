package br.com.fiap.wire;

import br.com.fiap.wire.entity.SensorIOT;
import br.com.fiap.wire.repository.SensorIOTRepository;
import br.com.fiap.wire.service.SensorIOTService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SensorIOTServiceTest {

    @Mock
    private SensorIOTRepository sensoriotRepository;

    @InjectMocks
    private SensorIOTService sensorIOTService;

    @Test
    void shouldReturnFirstSensorWhenListIsNotEmpty() {
        // arrange
        SensorIOT sensor = new SensorIOT();
        sensor.setId(1L);
        sensor.setStatus("ativo");

        // simula o repositório retornando uma lista com um sensor
        when(sensoriotRepository.findAll()).thenReturn(List.of(sensor));

        // act
        SensorIOT resultado = sensorIOTService.getStatus();

        // assert
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("ativo", resultado.getStatus());
    }

    @Test
    void shouldThrowExceptionWhenListIsEmpty() {
        // arrange
        // simula o repositório retornando uma lista vazia
        when(sensoriotRepository.findAll()).thenReturn(Collections.emptyList());

        // act & assert
        // verifica se uma indexoutofboundsexception é lançada ao tentar acessar o índice 0 de uma lista vazia
        assertThrows(IndexOutOfBoundsException.class, () -> {
            sensorIOTService.getStatus();
        });
    }
}
