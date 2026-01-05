package com.project.lovableClone.service.impl;

import com.project.lovableClone.dto.subscription.CheckoutRequest;
import com.project.lovableClone.dto.subscription.CheckoutResponse;
import com.project.lovableClone.dto.subscription.PortalResponse;
import com.project.lovableClone.dto.subscription.SubscriptionResponse;
import com.project.lovableClone.service.SubscriptionService;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionServiceImpl implements SubscriptionService {
    @Override
    public SubscriptionResponse getCurrentSubscription(Long userId) {
        return null;
    }

    @Override
    public CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId) {
        return null;
    }

    @Override
    public PortalResponse openCustomerPortal(Long userId) {
        return null;
    }
}
