package com.capstone.paymentservice.service;

import com.capstone.paymentservice.entity.Payment;
import com.capstone.paymentservice.repository.PaymentRepository;
import com.capstone.paymentservice.service.strategy.PaymentStrategy;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final List<PaymentStrategy> strategies;
    private final PaymentRepository paymentRepository;
    private final KafkaProducerService kafkaProducerService;

    @Transactional
    public Payment processPayment(Payment payment) {
        // Find the strategy that supports the requested method
        PaymentStrategy strategy = strategies.stream()
                .filter(s -> s.supports(payment.getPaymentMethod()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Invalid Payment Method"));

        // Execute strategy logic
        strategy.process(payment.getAmount());

        // Standard post-processing logic
        payment.setTransactionId(UUID.randomUUID().toString());
        payment.setStatus("SUCCESS");
        payment.setTimestamp(LocalDateTime.now());

        Payment savedPayment = paymentRepository.save(payment);

        String message = String.format("{\"orderId\":\"%s\", \"status\":\"PAID\"}", savedPayment.getOrderId());
        kafkaProducerService.sendMessage("payment-topic", message);

        return savedPayment;
    }
}
