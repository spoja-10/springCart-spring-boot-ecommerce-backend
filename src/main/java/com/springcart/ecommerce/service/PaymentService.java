package com.springcart.ecommerce.service;

import com.springcart.ecommerce.dto.OrderDtos;
import com.springcart.ecommerce.entity.CustomerOrder;
import com.springcart.ecommerce.entity.OrderStatus;
import com.springcart.ecommerce.entity.Payment;
import com.springcart.ecommerce.exception.BadRequestException;
import com.springcart.ecommerce.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final OrderService orderService;
    private final PaymentRepository paymentRepository;

    public Payment processPayment(OrderDtos.PaymentRequest request) {
        CustomerOrder order = orderService.getOrder(request.orderId());
        if (order.getStatus() != OrderStatus.PENDING) {
            throw new BadRequestException("Only pending orders can be paid");
        }

        Payment payment = paymentRepository.save(Payment.builder()
                .order(order)
                .paymentMethod(request.paymentMethod())
                .transactionReference("MOCK-" + UUID.randomUUID())
                .success(true)
                .build());

        orderService.updateStatus(order.getId(), OrderStatus.PAID);
        return payment;
    }
}
