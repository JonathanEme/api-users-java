package com.example.api_users_java.Mapper;

import com.example.api_users_java.models.Post;
import com.example.api_users_java.dto.PostResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class PostMapper {

    public PostResponseDTO toDto(Post post) {
        // Asumiendo que el campo 'user' NO es nulo aquí
        return new PostResponseDTO(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getUser().getId(),
                post.getUser().getUsername()
        );
    }
}