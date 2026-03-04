package com.springcart.ecommerce.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "payments")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    private CustomerOrder order;

    @Column(nullable = false)
    private String paymentMethod;

    @Column(nullable = false)
    private String transactionReference;

    @Column(nullable = false)
    private boolean success;

    @Column(nullable = false, updatable = false)
    private Instant processedAt;

    @PrePersist
    public void onProcess() {
        processedAt = Instant.now();
    }
}
