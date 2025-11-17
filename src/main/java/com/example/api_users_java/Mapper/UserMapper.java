package com.example.api_users_java.Mapper;

import com.example.api_users_java.dto.UserResponseDTO;
import com.example.api_users_java.models.User;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class UserMapper {

    public UserResponseDTO toDto(User user) {
        if (user == null) {
            return null;
        }

        // 🔑 Transformamos la lista de objetos Post a una lista de IDs (Long)
        List<Long> postIds = user.getPosts().stream()
                .map(post -> post.getId())
                .collect(Collectors.toList());

        return new UserResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                postIds // Usamos la lista de IDs de posts
        );
    }
}