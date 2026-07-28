package com.project.lovableClone.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Plan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    @Column(unique = true)
    private String stripePriceId;
    private Integer maxProjects;
    private Integer maxTokensPerDay;
    private Integer maxPreviews; //Maximum number id previews allowed per plan
    private Boolean unlimitedAi;//Unlimited access to LLM, ignore maxTokensPerDay if true
    private Boolean active;
}
