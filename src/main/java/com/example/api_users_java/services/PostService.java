package com.example.api_users_java.services;

import com.example.api_users_java.models.Post;
// Importar DTO y Mapper
import com.example.api_users_java.repositories.PostRepository;
import com.example.api_users_java.dto.PostResponseDTO;
import com.example.api_users_java.Mapper.PostMapper;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PostService {

    public Post create(Post post) {
        return repo.save(post);
    }

    private final PostRepository repo;
    private final PostMapper mapper; // Inyectar el mapper

    public PostService(PostRepository repo, PostMapper mapper) { // Añadir al constructor
        this.repo = repo;
        this.mapper = mapper;
    }

    public List<PostResponseDTO> getAllDTOs() { // Nuevo método que devuelve DTOs
        return repo.findAll()
                .stream()
                .map(mapper::toDto) // Convertir cada Post a PostResponseDTO
                .toList();
    }

    // ... el resto de tus métodos sigue usando 'Post' internamente ...

    public PostResponseDTO getByIdDTO(Long id) { // Nuevo método para obtener un solo DTO
        return repo.findById(id)
                .map(mapper::toDto)
                .orElse(null);
    }

    public Post update(Long id, Post postData) {
        return repo.findById(id).map(existing -> {

            existing.setTitle(postData.getTitle());
            existing.setContent(postData.getContent());

            // si querés permitir cambiar el user:
            if (postData.getUser() != null) {
                existing.setUser(postData.getUser());
            }

            return repo.save(existing);

        }).orElse(null);
    }

    public boolean delete(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true; // Borrado exitoso
        }
        return false; // No se encontró el post
    }

}
