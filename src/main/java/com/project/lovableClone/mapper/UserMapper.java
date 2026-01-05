package com.project.lovableClone.mapper;

import com.project.lovableClone.dto.auth.SignupRequest;
import com.project.lovableClone.dto.auth.UserProfileResponse;
import com.project.lovableClone.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toEntity(SignupRequest signupRequest);
    UserProfileResponse toUserProfileResponse(User user);
}
