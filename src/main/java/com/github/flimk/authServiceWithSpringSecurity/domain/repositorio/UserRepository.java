package com.github.flimk.authServiceWithSpringSecurity.domain.repositorio;


import com.github.flimk.authServiceWithSpringSecurity.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String username);
}
