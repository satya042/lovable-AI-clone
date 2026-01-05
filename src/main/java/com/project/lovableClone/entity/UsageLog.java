package com.project.lovableClone.entity;

import java.time.Instant;

public class UsageLog {
    private Long id;
    private User user;
    private Project project;
    private String action;
    private Integer tokensUsed;
    private String metaData;// Store JSON of {model_used, prompt_used}
    private Instant createdAt;
}
