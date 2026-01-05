package com.project.lovableClone.entity;

import java.time.Instant;
import java.time.LocalDateTime;

public class ProjectFile {
    private Long id;
    private Project project;
    private String path;
    private String miniObjectKey;
    private User createdBy;
    private User updatedBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
