package com.capstone.paymentservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Data
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderId;
    private Double amount;
    private String paymentMethod; // e.g., CREDIT_CARD, UPI, NET_BANKING
    private String status;        // SUCCESS, FAILED
    private String transactionId;
    private LocalDateTime timestamp;
}