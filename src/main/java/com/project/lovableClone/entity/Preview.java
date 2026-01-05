package com.project.lovableClone.entity;

import com.project.lovableClone.entity.enums.PreviewStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Preview {
    private Long id;
    private Project project;
    private String namespace;
    private String podName;
    private String previousUrl;
    private PreviewStatus status;
    private LocalDateTime startedAt;
    private LocalDateTime terminatedAt;
    private LocalDateTime createdAt;
}
