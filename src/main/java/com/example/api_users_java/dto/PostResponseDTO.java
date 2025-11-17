package com.example.api_users_java.dto;

public record PostResponseDTO(
        Long id,
        String title,
        String content,
        Long userId, // Solo el ID del usuario
        String username // Y quizás su nombre de usuario
) {}