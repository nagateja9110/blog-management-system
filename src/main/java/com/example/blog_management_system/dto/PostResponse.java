package com.example.blog_management_system.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class PostResponse {
    private Long id;
    private String title;
    private String content;
    private String authorUsername;
    private Long authorId;
    private int commentCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}