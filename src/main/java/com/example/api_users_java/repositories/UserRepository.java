package com.example.api_users_java.repositories;

import com.example.api_users_java.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Método para buscar usuario por username
    Optional<User> findByUsername(String username);

    User findByEmail(String email);
}
