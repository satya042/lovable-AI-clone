package com.project.lovableClone.entity;

import com.project.lovableClone.entity.enums.MessageRole;

import java.time.LocalDateTime;

public class ChatMessage {
    private Long id;
    private ChatSession chatSession;
    private String content;
    private MessageRole role;
    private String toolCalls; // JSON Array of Tools called
    private Integer tokenUsed;
    private LocalDateTime createdAt;
}
