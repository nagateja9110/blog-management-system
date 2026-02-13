package com.example.blog_management_system.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
import com.example.blog_management_system.entity.Comment;

public interface  CommentRepository extends JpaRepository<Comment,Long> {
    List<Comment> findByPostId(Long postId);
    List<Comment>findByAuthorId(Long authorId);
}
