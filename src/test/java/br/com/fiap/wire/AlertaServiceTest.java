package br.com.fiap.wire;

import br.com.fiap.wire.entity.Alerta;
import br.com.fiap.wire.repository.AlertaRepository;
import br.com.fiap.wire.service.AlertaService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AlertaServiceTest {

    @Mock
    private AlertaRepository alertaRepository;

    @InjectMocks
    private AlertaService alertaService;

    @Test
    void shouldCreateAlertaSuccessfully() {

        // arrange
        Alerta alertaParaSalvar = new Alerta();
        alertaParaSalvar.setDescricao("Nível de poluição alto");

        Alerta alertaSalvo = new Alerta();
        alertaSalvo.setId(1L);
        alertaSalvo.setDescricao("Nível de poluição alto");

        when(alertaRepository.save(any(Alerta.class))).thenReturn(alertaSalvo);

        // act
        Alerta resultado = alertaService.createAlerta(alertaParaSalvar);

        // assert
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Nível de poluição alto", resultado.getDescricao());
    }
}
