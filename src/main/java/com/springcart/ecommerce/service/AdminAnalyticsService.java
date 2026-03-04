package com.springcart.ecommerce.service;

import com.springcart.ecommerce.entity.CustomerOrder;
import com.springcart.ecommerce.entity.OrderItem;
import com.springcart.ecommerce.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminAnalyticsService {
    private final OrderRepository orderRepository;

    public Map<String, Object> analytics() {
        var orders = orderRepository.findAll();
        BigDecimal totalSales = orders.stream()
                .map(CustomerOrder::getTotalAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Integer> productCounts = new HashMap<>();
        for (CustomerOrder order : orders) {
            for (OrderItem item : order.getItems()) {
                productCounts.merge(item.getProduct().getName(), item.getQuantity(), Integer::sum);
            }
        }

        String popularProduct = productCounts.entrySet().stream()
                .max(Comparator.comparingInt(Map.Entry::getValue))
                .map(Map.Entry::getKey)
                .orElse("N/A");

        return Map.of(
                "totalSales", totalSales,
                "totalOrders", orders.size(),
                "mostPopularProduct", popularProduct
        );
    }
}
