package com.project.lovableClone.service;


import com.project.lovableClone.dto.auth.UserProfileResponse;

public interface UserService {
    UserProfileResponse getProfile(Long userId);
}
