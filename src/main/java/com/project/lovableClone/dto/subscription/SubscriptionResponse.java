package com.project.lovableClone.dto.subscription;

import java.time.LocalDateTime;

public record SubscriptionResponse(
        PlanResponse plan,
        String status,
        LocalDateTime currentPeriodEnd,
        Long tokensUsedThisCycle
) {
}
