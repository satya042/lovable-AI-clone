package com.project.lovableClone.dto.auth;

public record AuthResponse(
        String token,
        UserProfileResponse user
) {

}
