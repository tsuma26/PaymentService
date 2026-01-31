package com.capstone.paymentservice.service.strategy;

import org.springframework.stereotype.Component;

@Component
public class CreditCardPaymentStrategy implements PaymentStrategy {

    @Override
    public boolean supports(String method) {
        return "CREDIT_CARD".equalsIgnoreCase(method);
    }

    @Override
    public void process(Double amount) {
        // Logic for Stripe/Square API integration
        System.out.println("Processing Credit Card payment of $" + amount);
    }
}
