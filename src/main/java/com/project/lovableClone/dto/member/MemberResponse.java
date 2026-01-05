package com.project.lovableClone.dto.member;

import com.project.lovableClone.entity.enums.ProjectRole;

import java.time.LocalDateTime;

public record MemberResponse(
        Long userId,
        String username,
        String name,
        ProjectRole projectRole,
        LocalDateTime invitedAt
) {
}
