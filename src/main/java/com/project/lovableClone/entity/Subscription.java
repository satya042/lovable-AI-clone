package com.project.lovableClone.entity;

import com.project.lovableClone.entity.enums.SubscriptionStatus;

import java.time.LocalDate;

public class Subscription {
    private Long id;
    private User user;
    private Plan plan;
    private SubscriptionStatus status;
    private String  stripeCustomerId;
    private String stripeSubscriptionId;
    private LocalDate currentPeriodStart;
    private LocalDate currentPeriodEnd;
    private Boolean cancelAtPeriodEnd;
    private LocalDate createAt;
    private LocalDate updatedAt;

  }
