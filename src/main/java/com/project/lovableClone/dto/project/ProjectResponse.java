package com.project.lovableClone.dto.project;

import com.project.lovableClone.dto.auth.UserProfileResponse;

import java.time.LocalDateTime;

public record ProjectResponse(
        Long id,
        String name,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        UserProfileResponse owner
) {
}
