package com.github.flimk.authServiceWithSpringSecurity.controller;


import com.github.flimk.authServiceWithSpringSecurity.domain.dto.LoginRequest;
import com.github.flimk.authServiceWithSpringSecurity.domain.dto.LoginResponse;
import com.github.flimk.authServiceWithSpringSecurity.domain.dto.RegisterRequest;
import com.github.flimk.authServiceWithSpringSecurity.domain.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest request) {
        LoginResponse response = authService.login(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<LoginResponse> register(@RequestBody @Valid RegisterRequest request) {
        LoginResponse response = authService.register(request);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/hello")
    public ResponseEntity<String> hello () {
        return ResponseEntity.ok("Ola");
    }
}
