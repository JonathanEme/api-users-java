package com.example.api_users_java.dto;

public record UserRequestDTO(
        String username,
        String email,
        String password // Opcional, si permite cambiar la contraseña
) {}