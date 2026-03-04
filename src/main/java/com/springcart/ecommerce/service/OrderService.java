package com.springcart.ecommerce.service;

import com.springcart.ecommerce.dto.OrderDtos;
import com.springcart.ecommerce.entity.*;
import com.springcart.ecommerce.exception.BadRequestException;
import com.springcart.ecommerce.exception.NotFoundException;
import com.springcart.ecommerce.repository.OrderRepository;
import com.springcart.ecommerce.repository.ProductRepository;
import com.springcart.ecommerce.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Transactional
    public CustomerOrder createOrder(String customerEmail, OrderDtos.CreateOrderRequest request) {
        User user = userRepository.findByEmail(customerEmail).orElseThrow(() -> new NotFoundException("User not found"));

        CustomerOrder order = CustomerOrder.builder()
                .customer(user)
                .status(OrderStatus.PENDING)
                .totalAmount(BigDecimal.ZERO)
                .items(new ArrayList<>())
                .build();

        BigDecimal total = BigDecimal.ZERO;

        for (OrderDtos.OrderItemRequest itemReq : request.items()) {
            Product product = productRepository.findById(itemReq.productId())
                    .orElseThrow(() -> new NotFoundException("Product not found: " + itemReq.productId()));
            if (product.getInventoryQuantity() < itemReq.quantity()) {
                throw new BadRequestException("Insufficient inventory for product: " + product.getName());
            }

            product.setInventoryQuantity(product.getInventoryQuantity() - itemReq.quantity());
            productRepository.save(product);

            BigDecimal lineTotal = product.getPrice().multiply(BigDecimal.valueOf(itemReq.quantity()));
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemReq.quantity())
                    .unitPrice(product.getPrice())
                    .lineTotal(lineTotal)
                    .build();

            order.getItems().add(orderItem);
            total = total.add(lineTotal);
        }

        order.setTotalAmount(total);
        return orderRepository.save(order);
    }

    public List<CustomerOrder> getOrdersForUser(String email) {
        return orderRepository.findByCustomerEmail(email);
    }

    public CustomerOrder getOrder(Long id) {
        return orderRepository.findById(id).orElseThrow(() -> new NotFoundException("Order not found"));
    }

    public CustomerOrder updateStatus(Long orderId, OrderStatus status) {
        CustomerOrder order = getOrder(orderId);
        order.setStatus(status);
        return orderRepository.save(order);
    }
}
