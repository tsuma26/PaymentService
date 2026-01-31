package com.capstone.paymentservice.service.strategy;

public interface PaymentStrategy {
    boolean supports(String method);
    void process(Double amount);
}
