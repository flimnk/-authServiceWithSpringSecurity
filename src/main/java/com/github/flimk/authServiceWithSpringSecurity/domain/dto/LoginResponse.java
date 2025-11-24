package com.github.flimk.authServiceWithSpringSecurity.domain.dto;
public record LoginResponse(
        String token,
        String role
) {

}