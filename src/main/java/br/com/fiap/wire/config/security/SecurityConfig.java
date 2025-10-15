package br.com.fiap.wire.config.security;
import br.com.fiap.wire.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private UserRepository userRepository;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        // Desabilita o CSRF (necessário para alguns testes com POST)
        http.csrf().disable()
                .authorizeHttpRequests()

                // Permite o acesso a todos os endpoints sem autenticação
                .anyRequest().permitAll();

        return http.build();
    }
}