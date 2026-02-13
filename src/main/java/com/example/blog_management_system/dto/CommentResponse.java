package com.example.blog_management_system.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CommentResponse {
    private Long id;
    private String content;
    private String authorUsername;
    private Long authorId;
    private Long postId;
    private LocalDateTime createdAt;
}
