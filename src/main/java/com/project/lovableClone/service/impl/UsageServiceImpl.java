package com.project.lovableClone.service.impl;

import com.project.lovableClone.dto.subscription.PlanLimitsResponse;
import com.project.lovableClone.dto.subscription.UsageTodayResponse;
import com.project.lovableClone.service.UsageService;
import org.springframework.stereotype.Service;

@Service
public class UsageServiceImpl implements UsageService {
    @Override
    public UsageTodayResponse getTodayUsageOfUser(Long userId) {
        return null;
    }

    @Override
    public PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId) {
        return null;
    }
}
