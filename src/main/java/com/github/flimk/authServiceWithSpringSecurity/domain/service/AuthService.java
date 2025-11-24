package com.github.flimk.authServiceWithSpringSecurity.domain.service;

import com.github.flimk.authServiceWithSpringSecurity.domain.Role;
import com.github.flimk.authServiceWithSpringSecurity.domain.User;
import com.github.flimk.authServiceWithSpringSecurity.domain.dto.LoginRequest;
import com.github.flimk.authServiceWithSpringSecurity.domain.dto.LoginResponse;
import com.github.flimk.authServiceWithSpringSecurity.domain.dto.RegisterRequest;
import com.github.flimk.authServiceWithSpringSecurity.domain.repositorio.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@RequiredArgsConstructor
@Service
public class AuthService {
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public LoginResponse register (RegisterRequest request){
        if (userRepository.findByEmail(request.email()).isPresent())
            throw  new ResponseStatusException(HttpStatus.BAD_REQUEST, "Usuario ja existe");

        String encodedPassword = passwordEncoder.encode(request.password());
        User user = new User();
        user.setProfessorId(request.professorId());
        user.setEmail(request.email());
        user.setPassword(encodedPassword);
        user.setRole(request.role().equalsIgnoreCase("ADMIN") ? Role.ADMIN : Role.PROFESSOR);
        String token = jwtService.generateToken(user);
        userRepository.save(user);
        return new LoginResponse(token, user.getRole().name());
    }

    @Transactional(readOnly = true)
    public LoginResponse login (LoginRequest request)  {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.email(), request.password())
            );
        } catch (AuthenticationException e) {
            throw new RuntimeException("Credenciais inválidas", e);
        }
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

        String token = jwtService.generateToken(user);
        return new LoginResponse(token, user.getRole().name());

    }

}
