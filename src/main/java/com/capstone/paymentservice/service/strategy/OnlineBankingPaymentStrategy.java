package com.capstone.paymentservice.service.strategy;

import org.springframework.stereotype.Component;

@Component
public class OnlineBankingPaymentStrategy implements PaymentStrategy {

    @Override
    public boolean supports(String method) {
        return "NET_BANKING".equalsIgnoreCase(method);
    }

    @Override
    public void process(Double amount) {
        // Logic for Bank Redirect/API integration
        System.out.println("Processing Net Banking payment of $" + amount);
    }
}
