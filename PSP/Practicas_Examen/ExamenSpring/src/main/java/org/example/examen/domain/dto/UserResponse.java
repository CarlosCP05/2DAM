package org.example.examen.domain.dto;

public record UserResponse(
        Long id,
        String username,
        String email,
        String nombre
) {
}
