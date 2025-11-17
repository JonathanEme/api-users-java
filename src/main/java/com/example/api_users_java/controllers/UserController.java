package com.example.api_users_java.controllers;

import com.example.api_users_java.models.User;
import com.example.api_users_java.services.UserService;
import com.example.api_users_java.dto.UserResponseDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 🏆 GET para listar todos los usuarios
    @GetMapping
    public List<UserResponseDTO> list() {
        // Llama al nuevo método que devuelve List<UserResponseDTO>
        return userService.findAllDTOs();
    }

    // 🏆 GET para obtener un usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> get(@PathVariable Long id) {
        // Llama al nuevo método que devuelve Optional<UserResponseDTO>
        return userService.findByIdDTO(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> update(@PathVariable Long id, @Valid @RequestBody User userDetails) {

        // Obtener el usuario autenticado del JWT
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentEmail = auth.getName(); // Email del JWT

        // Buscar el usuario en la DB
        Optional<User> currentUserOpt = userService.findByEmail(currentEmail);

        if (currentUserOpt.isEmpty() || !currentUserOpt.get().getId().equals(id)) {
            return ResponseEntity.status(403).build(); // Forbidden si intenta modificar otro usuario
        }

        UserResponseDTO updatedDTO = userService.update(id, userDetails);
        return ResponseEntity.ok(updatedDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {

        // Obtener el usuario autenticado del JWT
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentEmail = auth.getName(); // Email del JWT

        Optional<User> currentUserOpt = userService.findByEmail(currentEmail);

        if (currentUserOpt.isEmpty() || !currentUserOpt.get().getId().equals(id)) {
            return ResponseEntity.status(403).build(); // Forbidden si intenta borrar otro usuario
        }

        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}