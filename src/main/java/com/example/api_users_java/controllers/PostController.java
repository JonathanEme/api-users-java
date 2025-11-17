package com.example.api_users_java.controllers;

import com.example.api_users_java.models.Post;
import com.example.api_users_java.services.PostService;
// Importar el DTO
import com.example.api_users_java.dto.PostResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.api_users_java.Mapper.PostMapper;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private final PostService service;
    private final PostMapper mapper;

    public PostController(PostService service, PostMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    // AHORA DEVUELVE List<PostResponseDTO>
    @GetMapping
    public List<PostResponseDTO> list() {
        return service.getAllDTOs();
    }

    // AHORA DEVUELVE PostResponseDTO
    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        PostResponseDTO postDTO = service.getByIdDTO(id);
        if (postDTO == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(postDTO);
    }

    @PostMapping
    public ResponseEntity<PostResponseDTO> create(@Valid @RequestBody Post post) {
        Post createdPost = service.create(post);

        // 🚀 Solución: Mapeamos la entidad creada a DTO antes de devolverla
        PostResponseDTO responseDTO = mapper.toDto(createdPost);

        return ResponseEntity.ok(responseDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PostResponseDTO> update(@PathVariable Long id, @Valid @RequestBody Post post) {
        Post updated = service.update(id, post);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        // 🚀 Solución: Mapeamos la entidad actualizada a DTO antes de devolverla
        PostResponseDTO responseDTO = mapper.toDto(updated);

        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        boolean deleted = service.delete(id);

        if (deleted) {
            // 204 No Content (No hay cuerpo de respuesta)
            return ResponseEntity.noContent().build();
        }

        // 404 Not Found
        return ResponseEntity.notFound().build();
    }

}