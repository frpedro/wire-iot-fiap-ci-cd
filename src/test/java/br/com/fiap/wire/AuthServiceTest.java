package br.com.fiap.wire;

import br.com.fiap.wire.config.security.JwtUtil;
import br.com.fiap.wire.entity.User;
import br.com.fiap.wire.repository.UserRepository;
import br.com.fiap.wire.service.AuthService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository usuarioRepository;

    @InjectMocks
    private AuthService authService;

    // mock para o método estático jwtutil.gerartoken()
    private MockedStatic<JwtUtil> mockedJwtUtil;

    @BeforeEach
    void setUp() {
        // inicia o mock estático antes de cada teste
        mockedJwtUtil = Mockito.mockStatic(JwtUtil.class);
    }

    @AfterEach
    void tearDown() {
        // fecha o mock estático depois de cada teste para não interferir em outros
        mockedJwtUtil.close();
    }

    @Test
    void shouldAuthenticateAndReturnTokenWhenCredentialsAreValid() {
        // arrange
        String login = "testuser";
        String senha = "password123";
        String tokenFalso = "fake.jwt.token";

        User userDoBanco = new User();
        userDoBanco.setUser(login);
        userDoBanco.setPassword(senha);

        // simula o repositório encontrando o usuário
        when(usuarioRepository.findByUser(login)).thenReturn(Optional.of(userDoBanco));
        // simula a geração do token pelo método estático
        mockedJwtUtil.when(() -> JwtUtil.gerarToken(login)).thenReturn(tokenFalso);

        // act
        String tokenGerado = authService.autenticar(login, senha);

        // assert
        assertNotNull(tokenGerado);
        assertEquals(tokenFalso, tokenGerado);
    }

    @Test
    void shouldThrowExceptionWhenUserIsNotFound() {
        // arrange
        String login = "user.inexistente";
        String senha = "password123";

        // simula o repositório não encontrando o usuário
        when(usuarioRepository.findByUser(login)).thenReturn(Optional.empty());

        // act & assert
        // verifica se a exceção correta é lançada com a mensagem esperada
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            authService.autenticar(login, senha);
        });

        assertEquals("Usuário não encontrado", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionWhenPasswordIsInvalid() {
        // arrange
        String login = "testuser";
        String senhaCorreta = "password123";
        String senhaIncorreta = "wrongpassword";

        User userDoBanco = new User();
        userDoBanco.setUser(login);
        userDoBanco.setPassword(senhaCorreta);

        // simula o repositório encontrando o usuário
        when(usuarioRepository.findByUser(login)).thenReturn(Optional.of(userDoBanco));

        // act & assert
        // verifica se a exceção é lançada ao usar a senha incorreta
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            authService.autenticar(login, senhaIncorreta);
        });

        assertEquals("Senha inválida", exception.getMessage());
    }
}
