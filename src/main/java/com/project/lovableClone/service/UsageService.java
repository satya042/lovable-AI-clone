package com.project.lovableClone.service;

import com.project.lovableClone.dto.subscription.PlanLimitsResponse;
import com.project.lovableClone.dto.subscription.UsageTodayResponse;

public interface UsageService {
     UsageTodayResponse getTodayUsageOfUser(Long userId);

    PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId);

    void recordTokenUsage(Long userId, int actualTokens);
}
