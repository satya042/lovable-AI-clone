package com.project.lovableClone.service;

import com.project.lovableClone.dto.subscription.CheckoutRequest;
import com.project.lovableClone.dto.subscription.CheckoutResponse;
import com.project.lovableClone.dto.subscription.PortalResponse;
import com.stripe.model.StripeObject;

import java.util.Map;

public interface PaymentProcessor {

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request);

    PortalResponse openCustomerPortal();

    void handleWebhookEvent(String type, StripeObject stripeObject, Map<String, String> metadata);
}
