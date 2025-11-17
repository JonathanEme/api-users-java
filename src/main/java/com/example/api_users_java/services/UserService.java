package com.example.api_users_java.services;

import com.example.api_users_java.models.User;
import com.example.api_users_java.repositories.UserRepository;
import com.example.api_users_java.dto.UserResponseDTO;
import com.example.api_users_java.Mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper; // ⬅️ Inyectar Mapper

    public UserService(UserRepository userRepository, UserMapper userMapper) { // ⬅️ Modificar constructor
        this.userRepository = userRepository;
        this.userMapper = userMapper; // Asignar
    }

    // 🏆 AHORA DEVUELVE DTOs: List<UserResponseDTO>
    public List<UserResponseDTO> findAllDTOs() {
        return userRepository.findAll().stream()
                .map(userMapper::toDto)
                .toList();
    }

    // 🏆 AHORA DEVUELVE un DTO: Optional<UserResponseDTO>
    public Optional<UserResponseDTO> findByIdDTO(Long id) {
        return userRepository.findById(id)
                .map(userMapper::toDto);
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public UserResponseDTO update(Long id, User updatedUserData) {
        return userRepository.findById(id).map(existingUser -> {

            // 1. Actualizar campos (solo si se proporcionan en la solicitud)
            if (updatedUserData.getUsername() != null) {
                existingUser.setUsername(updatedUserData.getUsername());
            }
            if (updatedUserData.getEmail() != null) {
                existingUser.setEmail(updatedUserData.getEmail());
            }
            // Nota: Manejo de contraseña (password) debe hacerse con PasswordEncoder si cambia
            // if (updatedUserData.getPassword() != null) {
            //     existingUser.setPassword(passwordEncoder.encode(updatedUserData.getPassword()));
            // }

            // 2. Guardar y mapear a DTO de respuesta
            User savedUser = userRepository.save(existingUser);
            return userMapper.toDto(savedUser); // Mapeamos a DTO antes de devolver

        }).orElse(null); // Retorna null si el usuario no existe
    }

    // asegúrate de que use el ID
    public boolean delete(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<User> findByEmail(String email) {
        return Optional.ofNullable(userRepository.findByEmail(email));
    }
}