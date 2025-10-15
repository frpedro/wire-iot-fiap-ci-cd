package br.com.fiap.wire;

import br.com.fiap.wire.entity.Setor;
import br.com.fiap.wire.repository.SetorRepository;
import br.com.fiap.wire.service.SetorService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SetorServiceTest {

    @Mock
    private SetorRepository setorRepository;

    @InjectMocks
    private SetorService setorService;

    @Test
    void shouldUpdateResponsavelWhenSetorExists() {
        // arrange
        Long setorId = 1L;
        String novoResponsavel = "joão silva";

        Setor setorOriginal = new Setor();
        setorOriginal.setId(setorId);
        setorOriginal.setResponsavel("maria souza");

        Setor setorAtualizado = new Setor();
        setorAtualizado.setId(setorId);
        setorAtualizado.setResponsavel(novoResponsavel);

        // simula o findbyid encontrando o setor
        when(setorRepository.findById(setorId)).thenReturn(Optional.of(setorOriginal));
        // simula o save retornando o setor com o responsável atualizado
        when(setorRepository.save(any(Setor.class))).thenReturn(setorAtualizado);

        // act
        Setor resultado = setorService.updateResponsavel(setorId, novoResponsavel);

        // assert
        assertNotNull(resultado);
        assertEquals(setorId, resultado.getId());
        assertEquals(novoResponsavel, resultado.getResponsavel());
    }

    @Test
    void shouldThrowExceptionWhenSetorDoesNotExist() {
        // arrange
        Long setorIdInexistente = 99L;
        String novoResponsavel = "joão silva";

        // simula o findbyid não encontrando o setor
        when(setorRepository.findById(setorIdInexistente)).thenReturn(Optional.empty());

        // act & assert
        // verifica se a exceção correta é lançada com a mensagem esperada
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            setorService.updateResponsavel(setorIdInexistente, novoResponsavel);
        });

        assertEquals("Setor não encontrado", exception.getMessage());
    }
}
