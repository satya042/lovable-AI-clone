package com.project.lovableClone.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "usage_logs", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "date"}) // One log per user per day
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsageLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

//    private Project project;
//    private String action;
    private Integer tokensUsed;
//    private String metaData;// Store JSON of {model_used, prompt_used}
//    private Instant createdAt;

    @Column(nullable = false)
    private LocalDate date;
}
