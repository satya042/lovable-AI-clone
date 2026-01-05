package com.project.lovableClone.service;

import com.project.lovableClone.dto.subscription.CheckoutRequest;
import com.project.lovableClone.dto.subscription.CheckoutResponse;
import com.project.lovableClone.dto.subscription.PortalResponse;
import com.project.lovableClone.dto.subscription.SubscriptionResponse;

public interface SubscriptionService {
    SubscriptionResponse getCurrentSubscription(Long userId);

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
