package com.example.blog_management_system.repository;
import java.util.*;
import com.example.blog_management_system.entity.Post;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post,Long> {
 
    List<Post>findByAuthorId(Long authorId);
    List<Post>findByTitleContainingIgnoreCase(String kwyword);
    
} 