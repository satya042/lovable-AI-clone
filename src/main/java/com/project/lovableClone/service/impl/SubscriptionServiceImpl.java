package com.project.lovableClone.service.impl;

import com.project.lovableClone.dto.subscription.SubscriptionResponse;
import com.project.lovableClone.entity.enums.SubscriptionStatus;
import com.project.lovableClone.service.SubscriptionService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {
    @Override
    public SubscriptionResponse getCurrentSubscription() {
        return null;
    }


    @Override
    public void activateSubscription(Long userId, Long planId, String subscriptionId, String customerId) {

    }

    @Override
    public void updateSubscription(String gatewaySubscriptionId, SubscriptionStatus status, LocalDateTime periodStart, LocalDateTime periodEnd, Boolean cancelAtPeriodEnd, Long planId) {

    }

    @Override
    public void cancelSubscription(String gatewaySubscriptionId) {

    }

    @Override
    public void renewSubscriptionPeriod(String subId, LocalDateTime periodStart, LocalDateTime periodEnd) {

    }

    @Override
    public void markSubscriptionPastDue(String subId) {

    }

    @Override
    public boolean canCreateNewProject() {
        return false;
    }
}
