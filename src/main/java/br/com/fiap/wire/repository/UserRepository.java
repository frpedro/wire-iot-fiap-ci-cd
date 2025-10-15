package br.com.fiap.wire.repository;

import br.com.fiap.wire.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUser(String User);

}
