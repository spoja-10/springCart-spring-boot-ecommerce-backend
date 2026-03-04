package com.springcart.ecommerce.controller;

import com.springcart.ecommerce.dto.OrderDtos;
import com.springcart.ecommerce.entity.CustomerOrder;
import com.springcart.ecommerce.entity.OrderStatus;
import com.springcart.ecommerce.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public CustomerOrder createOrder(Authentication authentication, @Valid @RequestBody OrderDtos.CreateOrderRequest request) {
        return orderService.createOrder(authentication.getName(), request);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('CUSTOMER', 'ADMIN')")
    public List<CustomerOrder> myOrders(Authentication authentication) {
        return orderService.getOrdersForUser(authentication.getName());
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public CustomerOrder updateStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        return orderService.updateStatus(id, status);
    }
}
