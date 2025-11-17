package com.example.api_users_java.repositories;

import com.example.api_users_java.models.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    // Lista los posts de un usuario específico
    List<Post> findByUserId(Long userId);
}
