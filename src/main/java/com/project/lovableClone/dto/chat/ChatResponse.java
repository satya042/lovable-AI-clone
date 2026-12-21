package com.project.lovableClone.dto.chat;

import com.project.lovableClone.entity.enums.MessageRole;

import java.time.LocalDateTime;
import java.util.List;

public record ChatResponse(
        Long id,
        MessageRole role,
        List<ChatEventResponse> events,
        String content,
        Integer tokensUsed,
        LocalDateTime createdAt

) {
}
