package com.springcart.ecommerce.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class OrderDtos {
    public record OrderItemRequest(@NotNull Long productId, @NotNull @Min(1) Integer quantity) {}

    public record CreateOrderRequest(@NotEmpty List<@Valid OrderItemRequest> items) {}

    public record PaymentRequest(@NotNull Long orderId, @NotNull String paymentMethod) {}
}
