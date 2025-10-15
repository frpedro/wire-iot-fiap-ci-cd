package br.com.fiap.wire.service;
import br.com.fiap.wire.config.security.JwtUtil;
import br.com.fiap.wire.entity.User;
import br.com.fiap.wire.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository usuarioRepository;

    public String autenticar(String login, String senha) {

        User user = usuarioRepository.findByUser(login)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!user.getPassword().equals(senha)) {
            throw new RuntimeException("Senha inválida");
        }

        return JwtUtil.gerarToken(user.getUser());
    }
}