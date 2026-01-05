package com.project.lovableClone.entity;

import java.time.LocalDateTime;

public class ChatSession {
    private Project project;
    private  User user;
    private String title;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deletedAt; // Soft Delete
}
