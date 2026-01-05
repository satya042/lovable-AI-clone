package com.project.lovableClone.entity;

import lombok.Getter;
import lombok.Setter;

//@Entity
@Getter
@Setter
public class Plan {
    private Long id;
    private String name;
    private String stripePriceId;
    private Integer maxProjects;
    private Integer maxTokensPerDay;
    private Integer maxPreviews; //Maximum number id previews allowed per plan
    private Boolean unlimitedAi;//Unlimited access to LLM, ignore maxTokensPerDay if true
    private Boolean active;
}
