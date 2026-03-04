package com.springcart.ecommerce.controller;

import com.springcart.ecommerce.dto.OrderDtos;
import com.springcart.ecommerce.entity.Payment;
import com.springcart.ecommerce.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public Payment pay(@Valid @RequestBody OrderDtos.PaymentRequest request) {
        return paymentService.processPayment(request);
    }
}
