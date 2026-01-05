package com.project.lovableClone.dto.auth;

public record UserProfileResponse(
        Long id,
        String username,
        String name
) {
}
