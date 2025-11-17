package com.example.api_users_java.dto;

import java.util.List;

/**
 * DTO utilizado para devolver información de un Usuario.
 * Omite el campo 'password' por seguridad y reemplaza List<Post>
 * con List<Long> para evitar la recursividad.
 */
public record UserResponseDTO(
        Long id,
        String username,
        String email,
        List<Long> postIds // Rompe la recursividad
) {}